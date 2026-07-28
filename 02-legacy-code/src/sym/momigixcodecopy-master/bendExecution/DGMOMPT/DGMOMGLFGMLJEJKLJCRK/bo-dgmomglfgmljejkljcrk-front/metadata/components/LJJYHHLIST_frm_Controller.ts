import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class LJJYHHLISTFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
 * 还回点击事件
 * @remarks 
 * @returns 
 */
  toolBarItemClick(): any {
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"];
    console.log("selectdata", selectdata)
    let selectdataids = selectdata.map(val => {
      return {
        "ID": val.data.id,//行id
        "newBBID": val.data['momNewBBID']['momNewBBID'],//新报表id
        "oldBBID": val.data['momOldBBID']['momOldBBID'],//旧报表id
        "number": String(val.data['momReturnNumber'])//本次还回数量
      }
    })
    let flag = selectdata.some(val => { return !val.data.momReturnNumber });
    let flag2 = selectdata.some(val => { return Number(val.data.momReturnNumber) > Number(val.data.momJCNumber) - Number(val.data.momJRNumber) });
    if (selectdata.length == 0) {
      return this.messageService.warning("请选择需要还回的数据!")
    } else if (flag) {
      return this.messageService.warning("请填写还回数量!")
    } else if (flag2) {
      return this.messageService.warning("本次还回数量不能大于借用数量-已还回数量!")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'savehhdata';
      const body = {
        data: selectdataids,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.commandService.execute("Load1")//调用主表的加载
        })
      })
    }
  }


  /**
   * 按钮点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    console.log(9999999999)
  }
  /**
  * 初始化表格
  * @remarks 
  * @returns 
  */
  myload(): any {
       let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData.list)
    for (let i = 0; i < childData.length; i++) {
      childData[i]['momNumber'] =  childData[i]['momReturnNumber'];
    }
  }
  /**
 * 表格筛选
 * @remarks 
 * @returns 
 */
  mysearch(): any {
      let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData.list)
    for (let i = 0; i < childData.length; i++) {
         childData[i]['momNumber'] =  childData[i]['momReturnNumber'];
    }
  
  }
}