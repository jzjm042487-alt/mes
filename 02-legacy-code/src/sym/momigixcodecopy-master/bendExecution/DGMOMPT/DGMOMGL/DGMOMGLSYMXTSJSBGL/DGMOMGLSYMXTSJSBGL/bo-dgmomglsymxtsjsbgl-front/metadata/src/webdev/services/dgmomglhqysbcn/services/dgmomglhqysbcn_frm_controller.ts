import { Injectable } from '@angular/core';
// import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
// import { Injectable } from '@angular/core';
// import { FrameContext ,CommandContext, BindingData,} from '@farris/devkit';
// import { UIState, NgParam } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, CommandService, FormMessageService, NavigationService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';
@Injectable()
export class DGMOMGLHQySBCNFrmControllerService {
  constructor(
    //   private frameContext: FrameContext,
    //  private beActionService: BeActionService,
    //   private commandService: CommandService,
    //   private messageService: FormMessageService,
    private appContext: AppContext,
    private frameContext: FrameContext, private navigationService: NavigationService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService,
  ) { }
  /**
   * 验证是否多选
   * @remarks 
   * @returns 
   */
  method1(methods): any {
    //获取主表的选中状态

    console.log("选中的数据", methods)

    const datagrids = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid']);
    console.log("所有选中的数据", datagrids["checkedRows"])
    if (datagrids["checkedRows"].length < 1) {
      return this.messageService.error("请选择主表对应的设备!")
    } else if (datagrids["checkedRows"].length > 1) {
      return this.messageService.error("一次只能操作一条主表数据!")
    }
    //调用对应的方法
    this.commandService.execute(methods, "root-component")
  }
  /**
   * 逻辑删除
   * @remarks 
   * @returns 
   */
  delete(mainid, sonid): any {
    const righttable = this.frameContext.root.appContext.componentManager.get(['right-data-grid-component', 'right-data-grid']).data
    if (righttable.length < 1) {
      return this.messageService.error("子表没数据!")
    }else{
       return this.messageService.confirm("是否确认删除?").pipe(
      switchMap((value) => {
        if (value) {
          const repository = this.frameContext.repository as BefRepository<any>;
          const requestInfo = repository.restService.buildRequestInfo();
          //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
          const actionUri = 'isdelete';
          const body = {
            mainid,
            sonid,
            requestInfo: requestInfo
          }
          const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
          return action$.pipe(
            switchMap(() => {
              return this.frameContext.repository.updateById(sonid).pipe(
                tap(() => {
                  this.messageService.info("删除成功!");
                })
              )
            })
          )
        }
        return of({});
      }
      )
    )
    }
   
  }

}

