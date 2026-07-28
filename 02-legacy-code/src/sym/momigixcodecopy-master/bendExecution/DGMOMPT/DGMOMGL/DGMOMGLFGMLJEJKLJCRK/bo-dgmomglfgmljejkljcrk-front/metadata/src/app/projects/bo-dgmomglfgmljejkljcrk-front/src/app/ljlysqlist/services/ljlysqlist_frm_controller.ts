import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class LJLYSQLISTFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
   * 发放点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"];
    console.log(6666)
    //只能针对未发放
    let flag = selectdata.some(val => { return val.data.momDistributionStatus != 0 &&  val.data.momDistributionStatus !=3});
    let flag2 = selectdata.some(val => { return !val.data.momGrantNumber });
    let flag3=selectdata.some(val => { return val.data.momGrantNumber>val.data.momApplyNumbe-val.data.momHasGrantNumber });
    let flag4=selectdata.some(val => { return val.data.momInventory<0 || val.data.momGrantNumber>val.data.momInventory});


    let datas = selectdata.map(val => {
      return {
        id: val.data['id'],
        mainId: val.data['parentID'],
        bbId: val.data['momBBID'],
        momGrantNumber: String(val.data.momGrantNumber),
        applyNumber:String(val.data.momApplyNumber)
      }
    })

    if (selectdata.length == 0) {
      return this.messageService.error("请选择要发放的数据!")
    } else if (flag) {
      //有一个不是未发放就return
      return this.messageService.error("请选择未发放的数据进行发放处理!")
    }else if(flag2){
        return this.messageService.error("请填写发放数量!")
    } else if(flag3){
          return this.messageService.error("发放数量不能大于申请数量-已发放数量!")
    } else if(flag4){
          return this.messageService.error("库存不足!")
    }else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'partsdistribution';
      const body = {
        data: datas,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.commandService.execute("rootviewmodelmyload1")//调用主表的加载
        })
      })
    }
  }

  /**
   * 关闭点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //只能针对未发放
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"];
    console.log(77777)
    //只能针对未发放
    let flag = selectdata.some(val => { return val.data.momDistributionStatus != 0 });
    let childIds = selectdata.map(val => {
      return val.data['id']
      
    })

    if (selectdata.length == 0) {
      return this.messageService.error("请选择要关闭的数据!")
    } else if (flag) {
      //有一个不是未发放就return
      return this.messageService.error("请选择未发放的数据进行关闭处理!")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'closeapplication';
      const body = {
        childIds: childIds,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.commandService.execute("rootviewmodelmyload1")//调用主表的加载
        })
      })
    }
     
  }
   /**
   * 初始化表格
   * @remarks 
   * @returns 
   */
  myload(): any {
    //先走查询
     let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData.list)
    for (let i = 0; i < childData.length; i++) {
      childData[i]['momGrantNumber'] =  childData[i]['momApplyNumber']-childData[i]['momHasGrantNumber'];
    }

  }
   /**
   * 表格筛选
   * @remarks 
   * @returns 
   */
  mysearch(): any {
    //先走查询
     let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData.list)
    for (let i = 0; i < childData.length; i++) {
       childData[i]['momGrantNumber'] =  childData[i]['momApplyNumber']-childData[i]['momHasGrantNumber'];
    }
  }

  /**
   * 发放数量绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momGrantNumberFieldValueChanged(sqsl,ffsl): any {
      if(sqsl<ffsl){
    this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])['data'].forEach(item=>{
      // item['momNumber']=item['momJCNumber']
       this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData.setValue(['momGrantNumber'],item['momApplyNumber'] , true, true);
});
    //  return this.messageService.error("本次发放数量不能大于申请数量!")
    }
  }
}
