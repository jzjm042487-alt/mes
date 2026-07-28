import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class GSSHListFrmControllerService {
  constructor(
    private frameContext: FrameContext, 
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

//   /**
//    * updatedata
//    * @remarks 
//    * @returns 
//    */
//   toolBarItemClick(): any {
// //     //主表Id
// // private String Id;
// // //修改的工时
// // private String MomActualHour;
//      const seldata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"]
//     let data = seldata.map((item, i) => {
//       return {
//         "Id":item['id'],
//         "MomActualHour": String(item['data']['momActualHour']),
//       }
//     })
//     // console.log("888",data)

//     //调用系统保存方法
//     const repository = this.frameContext.repository as BefRepository<any>;
//     const requestInfo = repository.restService.buildRequestInfo();
//     //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
//     const actionUri = 'updatedata';
//     const body = {
//       datas: data,
//       requestInfo: requestInfo
//     }
//     const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
//     action$.subscribe(() => {
//       this.frameContext.repository.updateById("").subscribe(() => {
//         this.messageService.info("修改成功!");
//         this.commandService.execute("rootviewmodelFilter1","root-component")
//       })
//     })
//   }
}