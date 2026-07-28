import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { ResponseInfo, BefRepository } from '@farris/bef';

@Injectable()
export class DGMOMGLHQYWGCNListFrmControllerService {
  constructor(
    private commandService: CommandService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private frameContext: FrameContext
  ) { }

 /**
    *自定义保存关闭
    * @remarks 
    * @returns 
    */
  mysave() {
    // console.log(6666)
    let data = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).data;
    let flag = data.some((val, index) => {
       if (val.minWallThick == null && val.maxWallThick == null) {
        this.messageService.error(`请输入壁厚上限值或者壁厚下限值!`)
        return true
      }
      else if (val.maxWallThick!=null && val.minWallThick >= val.maxWallThick) {
        this.messageService.error(`第${index + 1}行,壁厚下限值不能大于壁厚上限值！`)
        return true
      }
      else if (val.maxWallThickComparator != null && val.minWallThickComparator == null) {
        this.messageService.error(`第${index + 1}行已经选择了壁厚下限值,请选择的壁厚下限值比较符！`)
        return true
      }else if (val.maxWallThickComparator != null && val.maxWallThickComparator == null){
        this.messageService.error(`第${index + 1}行已经选择了壁厚上限值,请选择的壁厚上限值比较符！`)
        return true
      }else{
        return false
      }
    })
    console.log(flag)
    //调用推送数据
    if (flag == true) {
      return
    } else {
      //调用系统保存方法
      this.commandService.execute("Save1")
    }

  }

 

    /**
*自定义删除
* @remarks 
* @returns 
*/
  mydel() {
    // console.log(66)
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
            this.commandService.execute("Load1")
        })
      })
    });
  }

}
