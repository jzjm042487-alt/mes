import { BeActionService, BaseDataService, VoVariableService, NotifyService, CommandService } from '@farris/mobile-command-services';
import { ViewModelContext, HttpClient, HttpMethod, HttpHeaders, HttpParams, HttpRequestConfig } from '@farris/mobile-devkit';
import { switchMap, map } from 'rxjs/operators';
import { format } from 'date-fns';
import { tap } from 'rxjs/operators';
import { BefRepository } from '@farris/mobile-bef';
export class BendTaskMfrmControllerService extends BaseDataService {
  public beActionService: BeActionService;
  public notifyService: NotifyService;
  private httpClient: HttpClient;
  private voVariableService: VoVariableService;
  private commandService: CommandService;
  constructor(viewModelContext: ViewModelContext
  ) {
    super(viewModelContext);
    this.httpClient = new HttpClient();
    this.voVariableService = this.getService<VoVariableService>(VoVariableService);
    this.commandService = this.getService<CommandService>(CommandService);
    this.beActionService = this.getService<BeActionService>(BeActionService);
    this.notifyService = this.getService<NotifyService>(NotifyService);
  }


   /**
   * 自定义跳转赋值变量传参
   * @remarks 
   * @returns 
   */
  mysendrouter(dispatcherOrderId){
    //获取变量dispatcherOrderId
    // this.viewModelContext.bindingData.i
    console.log(dispatcherOrderId,8888)
    sessionStorage.setItem("dispatcherOrderId",dispatcherOrderId);
    // this.commandService.execute("listpageviewmodelNavigate1")
  }
}