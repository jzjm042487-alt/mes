import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class GSTZWHFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
    *保存
    * @remarks 
    * @returns 
    */
  save() {
    // console.log("666")
    const seldata = this.frameContext.appContext.componentManager.get(['GSTZWH-0uqs-component_gstzwh_data-grid-component', 'dataGrid'])["checkedRows"]
    console.log("seldata",seldata)
    
    let data = seldata.map((item, i) => {
      return {
        "MomDispatcherOrderId": item['id'],
        "MomOriginalWorkHours":String(item['data']['baseTotalManHour']),//原始工时
        "MomActualHour": String(item['data']['momActualHour']),
        "MomCodeNumber":item['data']['momCodeNumber'],
        "MomBhbzMxId":item['data']['mombhbzmx']
        // "iiii":item['data']['momCodeNumber'],
      }
    })
console.log("888",data)
    
    let flag=data.some(item=>{
      // console.log("123456item",item)
      return ( item['MomActualHour']=='null' || item['MomActualHour']==null)
    })
    if(flag){
      return this.messageService.error("调整工时不能为空！")
    }else{
// console.log("888",data,"flag",flag)
    //调用系统保存方法
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'addgstzlistdata';
    const body = {
      datas: data,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe(() => {
      this.frameContext.repository.updateById("").subscribe(() => {
        this.messageService.info("新增成功!");
        this.commandService.execute("rootviewmodelClose1")
        this.commandService.execute("Filter1","root-component")
      })
    })
    }
    
  }
}