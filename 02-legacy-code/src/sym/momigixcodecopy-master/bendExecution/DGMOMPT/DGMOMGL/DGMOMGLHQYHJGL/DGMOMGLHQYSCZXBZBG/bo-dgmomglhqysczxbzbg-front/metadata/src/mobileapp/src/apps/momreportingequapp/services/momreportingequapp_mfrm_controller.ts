import { BaseDataService, CommandService, VoVariableService } from '@farris/mobile-command-services';
import { ViewModelContext } from '@farris/mobile-devkit';

export class MomReportingEquappMfrmControllerService extends BaseDataService {
  private commandService: CommandService;
  private voVariableService: VoVariableService;
  constructor(viewModelContext: ViewModelContext) {
    super(viewModelContext)
    this.commandService = this.getService<CommandService>(CommandService);
    this.voVariableService = this.getService<VoVariableService>(VoVariableService);
  }
  /**
      * 自定义加载
      * @remarks 
      * @returns 
      */
  myload() {
    //console.log(16)
    //调用路由跳转命令并且路由传参
    this.commandService.execute('LoadPageForList');
    //再执行自己的
    window.document.title='东锅MOM';

  }
  /**
      * 跳转传递页面数据
      * @remarks 
      * @returns 
      */
  sendData() {
    //console.log(16)
    //调用路由跳转命令并且路由传参
    this.commandService.execute('listpageviewmodelNavigate1');

  }
  /**
  * 筛选方案查询事件
  * @remarks 
  * @returns 
  */
  querySchemeOnQuery(): any {
    //console.log(999)
    //先查询再跳转
    //获取筛选的值
    const laniddat = this.viewModelContext.viewModel.uiState.filterState.filterData.productionLineCode;
    // laniddat = JSON.parse(laniddat);
    //console.log("获取筛选的值", laniddat)

    //设置vo上的变量Lanid
    if (laniddat.length > 0) {
      //设置了变量值传递给后端
      // this.viewModelContext.viewModel.uiState['lineid'] = laniddat;
      this.voVariableService.setValue('lineid', laniddat);
      //调用筛选加载
      this.commandService.execute("LoadDataForList")
    }

  }
  /**
* 产线编码值变化
* @remarks 
* @returns 
*/
  productionLineCode(val) {
    //console.log(val)

    //产线编码值变化后触发筛选命令,把值传入变量lineid里,产线id一般是32位,但是可能是50位左右
    if (val.length > 31) {
      this.voVariableService.setValue('lineid', val);
      this.viewModelContext.viewModel.uiState['lineid'] = val;
      this.commandService.execute("LoadDataForList")

    }
    //console.log(64)
  }
 

  /**
   * 按钮点击事件
   * @remarks 
   * @returns 
   */
  buttonClick(): any {
    //console.log(window.location.protocol)
  }
}
