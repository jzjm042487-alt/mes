import { BaseDataService, CommandService } from '@farris/mobile-command-services';
import { ViewModelContext } from '@farris/mobile-devkit';

export class MomReportTaskListMfrmControllerService extends BaseDataService {
  private commandService: CommandService;
  constructor(viewModelContext: ViewModelContext) {
    super(viewModelContext)
    this.commandService = this.getService<CommandService>(CommandService);
  }
  /**
      * 传递页面数据
      * @remarks 
      * @returns 
      */
  sendPageDatas() {
    // console.log(56)
    //获取当前的变量赋值
    var obj={
      dispatchOrderId:this.viewModelContext.bindingData.dispatchOrderId,
      teamId:this.viewModelContext.bindingData.teamId,
      planDate:this.viewModelContext.bindingData.planDate
    };
    this.viewModelContext.uiState.senddatas=obj;
    //调用路由跳转命令并且路由传参
    this.commandService.execute('listpageviewmodelNavigate1');

  }

}
