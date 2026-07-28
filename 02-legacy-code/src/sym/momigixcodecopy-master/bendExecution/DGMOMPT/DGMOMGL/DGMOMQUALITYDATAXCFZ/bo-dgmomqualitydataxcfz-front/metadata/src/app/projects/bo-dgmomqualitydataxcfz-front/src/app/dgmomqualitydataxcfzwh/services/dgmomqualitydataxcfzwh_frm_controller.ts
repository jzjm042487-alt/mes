import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { UIState, NgParam } from '@farris/devkit';
import { NavigationService, RouterService } from '@farris/command-services';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class DGMOMQUALITYDATAXCFZWHFrmControllerService {
  constructor(private frameContext: FrameContext,
    private navigationService: NavigationService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService
  ) { }

  /**
   * 分组类型值变化事件
   * @remarks 
   * @returns 
   */
  momGroupingTypeValueChanged(): any {
  }

  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  saveClick(momGroupingType): any {
    if(!momGroupingType){
      return this.messageService.info("分组类型必填!");
    }
    let data = (this.frameContext.bindingData.list).toArray()
    console.log(data)
    if(data.length==0){
      return this.messageService.info("无保存数据!");
    }else{
    let array = [];
    for (let i = 0; i < data.length; i++) {
      let id = data[i]['id'];
      array.push(id);

    }
    console.log(array,momGroupingType)
    let state = this.frameContext.bindingData.getValue(['momGroupingType']);
    momGroupingType
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const actionUri = 'batchadd';
    const body = {
      groupingType: momGroupingType.key,
      ids: array,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    return action$.pipe(
      tap((responseInfo: ResponseInfo) => {
        // this.messageService.info("批量新增成功!");
        this.commandService.execute('rootviewmodelSaveAndClose1');
      })
    )
  }
}
  }