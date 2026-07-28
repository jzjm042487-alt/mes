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
  // /**
  //    * 自定义加载
  //    * @remarks 
  //    * @returns 
  //    */
  // myload() {

  //   //获取上一个页面传递过来的路由变量
  //   let pid = this.viewModelContext.uiState.routerState.queryParams.pid;

  //   //设置到当前的VO变量
  //   // this.voVariableService.setValue("dispatcherOrderId",pid);
  //   // this.viewModelContext.viewModel.uiState.setPropertyValue('dispatcherOrderId', pid);
  //   // this.voVariableService.viewModel.uiState.setPropertyValue('dispatcherOrderId', pid);
  //   //  this.viewModelContext.viewModel.uiState['dispatcherOrderId']=pid
  //   this.voVariableService.setValue("dispatcherOrderId", pid);

  //   // this.
  //   console.log("pid", pid, "this.viewModelContext.viewModel.uiState.dispatcherOrderId", this.viewModelContext.viewModel.uiState.dispatcherOrderId)
  //   //调用自己的页面加载事件
  //   this.commandService.execute("LoadPageForList", "list-page-component")
  // }

  /**
   * 列表划线报工点击事件
   * @remarks 
   * @returns 
   */
  buttonClick(lineationFinshNum, dispatchNumber) {
    console.log(99999, lineationFinshNum, dispatchNumber)
    //获取当前列表中的弯管数量和划线完成量
    if (lineationFinshNum == dispatchNumber) {
      document.getElementById("btn1").setAttribute("disabled", "disabled");
      document.getElementById("btn1").style.backgroundColor = "#c1c1c1";
      this.notifyService.error('划线完成量不能大于弯管数量!')
    } else {
      //调用路由跳转命令
      this.commandService.execute("listpageviewmodelNavigate1", "list-page-component")
    }
  }

  /**
   * 列表弯管报工点击事件
   * @remarks 
   * @returns 
   */
  bendbuttonClick(lineationFinshNum, reportQty) {
    console.log(71, lineationFinshNum, reportQty)
    if (lineationFinshNum == reportQty) {
      this.notifyService.error('弯管完成数不能超过划线完成量!')
      document.getElementById("btn2").setAttribute("disabled", "disabled");
      document.getElementById("btn2").style.backgroundColor = "#c1c1c1";
    } else {
      //调用路由跳转命令
      this.commandService.execute("listpageviewmodelNavigate2", "list-page-component")

    }
  }
  /**
   * 划线完工数量绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  numericBoxFieldValueChanged(lineationFinshNum, dispatchNumber) {
    console.log(54, lineationFinshNum, dispatchNumber)
    if (lineationFinshNum == dispatchNumber) {
      this.notifyService.error('划线完成量不能大于弯管数量!')
      document.getElementById("button_4693").setAttribute("disabled", "disabled")
      document.getElementById("button_4693").style.backgroundColor = "#c1c1c1";
    }
  }

  /**
   * 划线报工卡片按钮
   * @remarks 
   * @returns 
   */
  numericBoxFieldreport(lineationFinshNum, dispatchNumber, btn, dispatcherDetailId, benNumber, scribeNumber) {
    let flag = (btn == 'button_4693') ? 0 : 1;
    console.log(lineationFinshNum, dispatchNumber, btn, flag, dispatcherDetailId, benNumber, scribeNumber);
    //列表的完工数量+现在在填写的划线完成量<弯管数量(列表)
    if ((lineationFinshNum+dispatchNumber)>dispatchNumber) {
      return this.notifyService.error('划线完成量不能大于弯管数量!')
    } else {
    //0是划线1是弯管
    //调用构件
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'bendreporting';
    const httpMethod = 'PUT';
    const _this = this;
    const body = {
      dispatcherDetailId: dispatcherDetailId,//
      benNumber: benNumber,
      scribeNumber: scribeNumber,
      flag: flag
    }
    this.beActionService.invokeAction(actionUri, httpMethod, null, null, body).subscribe(e => {
      _this.notifyService.info("报工成功!"),
        document.getElementById("button_4693").setAttribute("disabled", "disabled"),
        document.getElementById("button_4693").style.backgroundColor = "#c1c1c1"
    }

    );
    }
  }


  /**
    * 弯管报工卡片按钮
    * @remarks 
    * @returns 
    */
  bendreport(btn, dispatcherDetailId, benNumber, scribeNumber, lineationFinshNum, reportQty,dispatchNumber) {
    let flag = (btn == 'button_5486') ? 1 : 0;
    console.log(btn, dispatcherDetailId, flag);
    const actionUri = 'bendreporting';
    const httpMethod = 'PUT';
    const _this = this;
    const body = {
      dispatcherDetailId: dispatcherDetailId,
      benNumber: benNumber,
      scribeNumber: scribeNumber,
      flag: flag
    }
    let sum=benNumber+dispatchNumber;//benNumber是卡片上的弯管完成数,dispatchNumber是列表上的弯管数量
    if (benNumber==sum || benNumber>sum) {
      return this.notifyService.error('弯管完成数不能超过弯管数量!')
    } else {
    this.beActionService.invokeAction(actionUri, httpMethod, null, null, body).subscribe(e => {
      _this.notifyService.info("报工成功!"),
        document.getElementById("button_5486").setAttribute("disabled", "disabled"),
        document.getElementById("button_5486").style.backgroundColor = "#c1c1c1"
    })
    // .subscribe(e => {
    //   // const params = { action: 'noop' };
    //   this.routerService.goBack()
    // });
    }


  }
  /**
   * 报工数量绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  numericBoxFieldValueChanged2(dispatchNumber, reportQty) {
    //dispatchNumber 列表弯管数量 //reportQty//卡片弯管完成数
    console.log(75, dispatchNumber, reportQty);
    let uncompletedAmount = dispatchNumber - reportQty;//未完成数
    if (reportQty > uncompletedAmount) {
      this.notifyService.error('弯管完成数需要小于(弯管数量-弯管完成数)!')
      document.getElementById("button_5486").setAttribute("disabled", "disabled")
      document.getElementById("button_5486").style.backgroundColor = "#c1c1c1";
    }
  }
  /**
    * 查看简图
    * @remarks 
    * @returns 
    */
  showDraw(drawid) {
    console.log(drawid)
  }
  /**
  * 自定义取数
  * @remarks 
  * @returns 
  */
  myLoadData() {
    //获取上一个页面传递过来的路由变量
    // let pid = this.viewModelContext.uiState.routerState.queryParams.pid;
    let pid = sessionStorage.getItem("dispatcherOrderId");  
console.log("sessionstoragedispatcherOrderId",pid)
    this.viewModelContext.uiState.setPropertyValue("temp", {
      "dispatcherOrderId": pid,
    });
    const filters = [{
      Compare: 0,
      Expresstype: 0,
      FilterField: "dispatcherOrderId",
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