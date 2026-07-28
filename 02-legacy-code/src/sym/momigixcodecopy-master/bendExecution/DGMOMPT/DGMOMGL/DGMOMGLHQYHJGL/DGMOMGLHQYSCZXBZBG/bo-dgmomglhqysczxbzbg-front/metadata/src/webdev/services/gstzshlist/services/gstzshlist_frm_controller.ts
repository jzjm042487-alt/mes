import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class GSTZSHLISTFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }


  /**
    *审核
    * @remarks 
    * @returns 
    */
  shenhe(flag) {
    // console.log(flag)
// /主表Id
// private String Id;
// //派工单Id
// private String MomDispatcherOrderId;
// //调整后的工时
// private String MomActualHour;
const seldata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"];
const shenheflag=seldata.some(item=>{return item['data']['momAuditStatus']==1})
const shenheflag2=seldata.some(item=>{return item['data']['momAuditStatus']==2})

console.log("shenheflag==1",shenheflag)
if(seldata.length<1){
  return this.messageService.error("请先选择数据！")
}else if(flag==2 && shenheflag){//驳回
  return this.messageService.error("审核通过的数据不允许驳回！")

}else if(flag==2 && shenheflag2){
  return this.messageService.error("已驳回的数据无需重新驳回！")
}else{
let data = seldata.map((item, i) => {
      return {
        "Id": item['id'],
        "MomDispatcherOrderId": item['data']['momDispatcherOrderId']['momDispatcherOrderId'],
        "MomActualHour": String(item['data']['momActualHour']),
      }
    })
    // console.log("888",data)
  //调用系统保存方法
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'verify';
    const body = {
      datas: data,
      flag:flag,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe(() => {
      this.frameContext.repository.updateById("").subscribe(() => {
        this.messageService.info(flag==1?"已审核!":"已驳回!");
        this.commandService.execute("Filter1","root-component")
      })
    })
  }
}
    
}