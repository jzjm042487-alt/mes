import { Injectable } from '@angular/core';
import { FrameContext, CommandContext, BindingData, } from '@farris/devkit';
import { UIState, NgParam } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, CommandService, FormMessageService, NavigationService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class DesignatedWeldingMaterialSubstitutionFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private navigationService: NavigationService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService) { }

  /**
   * 添加物料点击事件
   * @remarks 
   * @returns 
   */
  addmaterial(): any {
    //调用帮助获取帮助的值赋值给对应卡片
  }

  /**
   * 添加部件点击事件
   * @remarks 
   * @returns 
   */
  addcomponent(): any {
    //调用帮助获取帮助的值赋值给对应卡片

  }

  /**
   * 取消点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //返回上一个列表页面
    history.go(-1)
  }

  /**
  *自定义保存
  * @remarks 
  * @returns 
  */
  mysave(mainid) {
    console.log("主表id", mainid)
    let sontabledata = this.frameContext.appContext.componentManager.get(['DesignatedWeldingMaterialSubstitution-8k7q-component_designatedweldingmaterialsubstitution_dgmomglhcdymx-component', 'dataGrid_dgmomglhcdymx']).data;
    let arr1 = sontabledata.map(val => {
      return val.momSubstituteMateriallD.momSubstituteMateriallD_MomMark + val.momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications
    });
    let str = arr1.join(",");
    str = mainid + "/" + str;//最终传值结果
    console.log("最终传值结果", str)
    // this.context.frameContext.appContext.frameContextManager.getFrameContextById("root-component")
    //调用保存
    //调用系统保存方法
    this.commandService.execute("Save1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'updatemergefields';//更新合并字段
      const body = {
        mainId: str,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById("").subscribe(() => {
          // this.messageService.info("保存成功!");
          // 刷新主表页面.....................
          //关闭此页面
          this.commandService.execute("rootviewmodelClose1")
        })
      })
    });
  }
}
