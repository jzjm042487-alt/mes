import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class DGMOMGLHQYCKYJPZCardFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 筛选方案查询事件
   * @remarks 
   * @returns 
   */
  querySchemeOnQuery(): any {
    //获取仓库筛选值
    //console.log("获取仓库筛选值", this.frameContext.viewModel.uiState['currentQueryConditions'][0].value.value[0].id)
    let storid = this.frameContext.viewModel.uiState['currentQueryConditions'][0].value.value[0].id;
    //先调用后端构件
    // this.commandService.execute("Save1").subscribe(() => {
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'savedata';
    const body = {
      ckId: storid,
      requestInfo: requestInfo
    }
    if (this.frameContext.viewModel.uiState['currentQueryConditions'][0].value.value == []) {
      this.messageService.error("请先选择仓库！")
    } else {
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          //调用正常的筛选
          this.commandService.execute("rootviewmodelFilter1")
        })
      })
    }
    // });
  }

  /**
   * 库存上限绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momInventoryUpperLimitFieldValueChanged(cksxvalue, ckxxvalue): any {
    //判断当前字段有没有值
    //console.log("88888", cksxvalue, ckxxvalue)
    //两个都没有值的话表格当前行的配置状态为未配置，一个有值就是已配置
    if (cksxvalue != null || ckxxvalue != null) {
      // this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLHQYCKYJPZCard-5174-component_dgmomglhqyckyjpzcard_data-grid-component").bindingData.setValue(['dgmomglhqykcyjpzs','momConfigurationState'],"1", true, true);
      this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLHQYCKYJPZCard-5174-component_dgmomglhqyckyjpzcard_data-grid-component").bindingData.setValue(['momConfigurationState'], "1", true, true);


      // this.frameContext.bindingData.setValue(['dgmomglhqykcyjpzs','momConfigurationState'], "1", true, true);
      // this.bindingData,setValue(['子表s', "关联字段本身", "关联字段本身_关联带出字段"], deliveryDate, true, true)
      // deliveryDate:赋值字段
      // true:是否同步
      // true:到变更集
    } else{
      this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLHQYCKYJPZCard-5174-component_dgmomglhqyckyjpzcard_data-grid-component").bindingData.setValue(['momConfigurationState'], "0", true, true);
    }

  }
}
