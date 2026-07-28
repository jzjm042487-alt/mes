import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { ResponseInfo, BefRepository } from '@farris/bef';
@Injectable()
export class DGMOMGLHQYJHCNWHFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
    *自定义保存关闭
    * @remarks 
    * @returns 
    */
  mysave() {
    // //console.log(6666)
    let data = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).data;
    let flag = data.some((val, index) => {
      if (val.momLowerLimitWallThickness == null && val.momUpperLimitWallThickness == null) {
        this.messageService.error(`请输入壁厚上限值或者壁厚下限值!`)
        return true
      }
      else if (val.momUpperLimitWallThickness != null && val.momLowerLimitWallThickness >= val.momUpperLimitWallThickness) {
        this.messageService.error(`第${index + 1}行,壁厚下限值不能大于壁厚上限值！`)
        return true
      }
      else if (val.momLowerLimitWallThickness != null && val.momLowerLimitOperator == null) {
        this.messageService.error(`第${index + 1}行已经选择了壁厚下限值,请选择的壁厚下限值比较符！`)
        return true
      } else if (val.momUpperLimitWallThickness != null && val.momUpperLimitOperator == null) {
        this.messageService.error(`第${index + 1}行已经选择了壁厚上限值,请选择的壁厚上限值比较符！`)
        return true
      } else {
        return false
      }
    })
    let flag2 = data.some((val, index) => {
      if (val.momRangeUpper == null && val.momRangeLower == null) {
        this.messageService.error(`请输入外径上限值或者外径下限值!`)
        return true
      }
      else if (val.momRangeUpper != null && val.momRangeLower >= val.momRangeUpper) {
        this.messageService.error(`第${index + 1}行,外径下限值不能大于外径上限值！`)
        return true
      }
      else if (val.momRangeLower != null && val.momRangeLowerOperator == null) {
        this.messageService.error(`第${index + 1}行已经选择了外径下限值,请选择的外径下限值比较符！`)
        return true
      } else if (val.momRangeUpper != null && val.momRangeUpperOperator == null) {
        this.messageService.error(`第${index + 1}行已经选择了外径上限值,请选择的外径上限值比较符！`)
        return true
      } else {
        return false
      }
    })
    //console.log(flag)
    //调用推送数据
    if (flag == true || flag2 == true) {
      return
    } else {
      //调用系统保存方法
      this.commandService.execute("Save1").subscribe(() => {
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'pushingdata';//推送数据
        const body = {
          requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe(() => {
          this.frameContext.repository.updateById('').subscribe(() => {
            // this.messageService.info("保存成功!");
            this.commandService.execute("rootviewmodelClose1")
          })
        })
      });
    }

  }


  /**自定义load
 * 
 */
  myload() {
    let action = this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").viewModel.uiState['action'];
    this.commandService.execute("Load1").subscribe(() => {
      if (action == 'Add1') {
        this.commandService.execute("Add1")
      } else if (action == 'Edit1') {
        this.commandService.execute("Edit1")
      }
    })

  }


  /**
*自定义删除
* @remarks 
* @returns 
*/
  myedel() {
    //console.log(66)
    //调用系统保存方法
    this.commandService.execute("rootviewmodelRemoveRows1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'pushingdata';//推送数据
      const body = {
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.commandService.execute("rootviewmodelClose1")
        })
      })
    });
  }


}