import { BaseDataService, CommandService, VoVariableService, LoadDataService } from '@farris/mobile-command-services';
import { ViewModelContext } from '@farris/mobile-devkit';
import { format } from 'date-fns';
export class WorkReportRecordsMfrmControllerService extends BaseDataService {
  private commandService: CommandService;
  private loadDataService: LoadDataService;

  private voVariableService: VoVariableService;
  constructor(viewModelContext: ViewModelContext) {
    super(viewModelContext)
    this.commandService = this.getService<CommandService>(CommandService);
    this.voVariableService = this.getService<VoVariableService>(VoVariableService);
    this.loadDataService = this.getService<LoadDataService>(LoadDataService);
  }
  // /**
  //     * 自定义页面初始加载
  //     * @remarks 
  //     * @returns 
  //     */
  // firstloadquery() {
  //   console.log(16)
  //   //先调用自己的方法
  //   this.changetemp();
  //   //再调用系统的页面加载命令
  //   this.commandService.execute("LoadDataForList")
  // }
  // /**
  //     * 筛选赋默认值
  //     * @remarks 
  //     * @returns 
  //     */
  // changetemp() {
  //   //获取当前的日期时间
  //   const nowtime = format(new Date(), 'yyyy-MM-dd HH:mm:ss');//获取当前时间
  //   const nowtime2 = nowtime.substr(0, 11) + "08:30:00";//获取当前时间
  //   this.viewModelContext.uiState.setPropertyValue("temp", {
  //     "MomEndTime": nowtime2,
  //   })

  //   // console.log(nowtime, nowtime2)
  // }
  /**
       * 自定义取数
       * @remarks 
       * @returns 
       */
  myLoadData() {
    //获取当前的日期时间
    const nowtime = format(new Date(), 'yyyy-MM-dd HH:mm:ss');//获取当前时间
    const nowtime2 = nowtime.substr(0, 11) + "08:30:00";//获取当前时间
        this.viewModelContext.uiState.setPropertyValue("temp", {
      "MomEndTime": nowtime2,
    });
    const filters = [{
      Compare: 0,
      Expresstype: 0,
      FilterField: "MomEndTime",
      Lbracket: "",
      Rbracket: "",
      Relation: 0,
      Value: nowtime2
    }];
    this.viewModelContext.uiState.setPropertyValue('filterState', {  filters});
    this.viewModelContext.root.uiState.setPropertyValue('filterState', { filters })
    
    //2.取数
    const filters1 = this.loadDataService.mergeFilters([], true);
    return this.loadDataService.loadForList(filters1)
  }
}