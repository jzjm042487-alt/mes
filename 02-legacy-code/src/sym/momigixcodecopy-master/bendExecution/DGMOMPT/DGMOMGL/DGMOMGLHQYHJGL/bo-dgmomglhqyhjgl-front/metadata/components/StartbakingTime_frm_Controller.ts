import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';

@Injectable()
export class StartbakingTimeFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }


  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  buttonClick(startTime): any {
    // console.log("主表id",startTime);
    //烘机管理的主表id
    let mainid=this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData['id'];
    //库存明细列表的ids
    let kcmxIds=this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_data-grid-component").bindingData.list['innerList']._tail.array.map(val=>{return val.id})
    // console.log("all3",startTime,mainid,kcmxIds);
    
    if(mainid && kcmxIds && startTime){
       //调用后端构件
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'savehbjlk';
      const body = {
        mainid:mainid,
        kcmxIds:kcmxIds,
        startTime:startTime,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("修改成功!");
          this.commandService.execute("rootviewmodelClose1")
          this.commandService.execute("Filter1","root-component")
        })
      })
    }else{
      this.messageService.error("请检查数据是否填写完整!")
    }
  }
}
