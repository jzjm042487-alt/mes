import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';


@Injectable()
export class DGMOMGLSYMXTSJSBTZCarfFormFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
   * 保存前赋值状态
   * @remarks 
   * @returns 
   */
  beforeSave(str, str2): any {
    // console.log("str,str2", str, str2)

    //判断当前是新增还是修改
    const action = this['context'].frameContext.uiState.action;
    if (action == 'LoadAndAdd1') {
      this.frameContext.bindingData.setValue(['momBy1'], '1', true, true)//
    } else if (action == 'LoadAndEdit1') {
      this.frameContext.bindingData.setValue(['momBy1'], '2', true, true)//
    }
    this['context'].frameContext.bindingData.momBy2 = this['context'].frameContext.uiState.momBy2
    // console.log(9999,this.frameContext.bindingData)
    //6636
    const _this = this
     if (str.includes('机加') && str2.includes('101')) {//6636
         this.commandService.execute('Save1').subscribe(
      () => {
          // console.log("str,str2", str, str2)
          const repository = this.frameContext.repository as BefRepository<any>;
          const requestInfo = repository.restService.buildRequestInfo();
          //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
          const actionUri = 'syndatatojk';
          const body = {
            requestInfo: requestInfo
          }
          const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
          action$.subscribe(() => {
            // console.log("this",this,'_this',this)
            _this.commandService.execute('rootviewmodelClose1')
          })
        }
        //工厂是101并且产线包含机加

      
    )
     }else{
       this.commandService.execute('rootviewmodelSaveAndClose1')
     }
 
  }

}
