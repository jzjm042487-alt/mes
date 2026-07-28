import { BeActionService, RouterService, LoadDataService, BaseDataService, VoVariableService, NotifyService, CommandService } from '@farris/mobile-command-services';
import { ViewModelContext, HttpClient, HttpMethod, HttpHeaders, HttpParams, HttpRequestConfig } from '@farris/mobile-devkit';
import { switchMap, map } from 'rxjs/operators';
import { format } from 'date-fns';
import { tap } from 'rxjs/operators';
import { BefRepository } from '@farris/mobile-bef';
export class DGMOMBendReportMfrmControllerService extends BaseDataService {
  public beActionService: BeActionService;
  public notifyService: NotifyService;
  private httpClient: HttpClient;
  private routerService: RouterService;
  private loadDataService: LoadDataService;
  private voVariableService: VoVariableService;
  private commandService: CommandService;
  constructor(viewModelContext: ViewModelContext
  ) {
    super(viewModelContext);
    this.httpClient = new HttpClient();
    this.routerService = this.getService<RouterService>(RouterService);
    this.loadDataService = this.getService<LoadDataService>(LoadDataService);
    this.voVariableService = this.getService<VoVariableService>(VoVariableService);
    this.commandService = this.getService<CommandService>(CommandService);
    this.beActionService = this.getService<BeActionService>(BeActionService);
    this.notifyService = this.getService<NotifyService>(NotifyService);
  }
  /**
     *管段跳转
     * @remarks 
     * @returns 
     */
  holesend(momHoleAssemblyNo) {
    console.log(28,momHoleAssemblyNo)
    sessionStorage.setItem("momHoleAssemblyNo", momHoleAssemblyNo);
    //跳转路由
    this.commandService.execute("listpageviewmodelNavigate1", "list-page-component")
  }
  /**
     * 传递孔组件编号跳转取数加载
     * @remarks 
     * @returns 
     */
  mysendcode() {
    //获取上一个页面传递过来的路由变量
    // let momHoleAssemblyNo = this.viewModelContext.uiState.routerState.queryParams.momHoleAssemblyNo;
    let pid=sessionStorage.getItem("momHoleAssemblyNo");
    console.log(42,pid)
    this.viewModelContext.uiState.setPropertyValue("temp", {
      "momHoleAssemblyNo": pid,
    });
    const filters = [{
      Compare: 0,
      Expresstype: 0,
      FilterField: "momHoleAssemblyNo",
      Lbracket: "",
      Rbracket: "",
      Relation: 0,
      Value: pid
    }];
    this.viewModelContext.uiState.setPropertyValue('filterState', { filters });
    this.viewModelContext.root.uiState.setPropertyValue('filterState', { filters })

    //2.取数
    const filters1 = this.loadDataService.mergeFilters(filters, true);
    return this.loadDataService.loadForList(filters1)

  }

}