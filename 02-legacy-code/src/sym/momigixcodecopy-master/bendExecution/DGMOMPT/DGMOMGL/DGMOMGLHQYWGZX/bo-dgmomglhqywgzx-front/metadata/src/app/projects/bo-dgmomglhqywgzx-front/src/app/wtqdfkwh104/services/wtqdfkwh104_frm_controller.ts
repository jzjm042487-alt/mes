import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { of } from 'rxjs';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class WTQDFKWH104FrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 组件初始化事件
   * @remarks 
   * @returns 
   */
  componentOnInit(): any {
    // console.log("初始化前")
    let action = this.frameContext.uiState['action']
    this.commandService.execute(action)
    // console.log("初始化后")

  }

  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(rectificationMeasures, handlingSituation, pictureafter): any {
    let dataarr;
    let refs = []
    // console.log("dataarr")

    if (this.frameContext['uiState']['show']) {
      refs = [
        { key: "pictureafter-mf83-component", name: "pictureafter-mf83-dataGrid" },
        { key: "picturebefore-component", name: "dataGrid_picturebefore" },
      ]

      let yourname=refs.find(item=>{return item.key==pictureafter})['name']
      dataarr = this.frameContext.appContext.componentManager.get([pictureafter, yourname])
    } else {

      refs = [
        { key: "data-grid-component", name: "dataGrid" },
        { key: "WTQDFKWH104-kaj7-component_wtqdfkwh104_picturebefore-component", name: "dataGrid_picturebefore" },
        { key: "WTQDFKWH104-kaj7-component_wtqdfkwh104_pictureafter-mf83-component", name: "pictureafter-mf83-dataGrid" },

      ]
      let yourname=refs.find(item=>{return item.key==pictureafter})['name']

      dataarr = this.frameContext.appContext.componentManager.get([pictureafter,yourname])
    }

    // console.log('rectificationMeasures,handlingSituation,pictureafter', rectificationMeasures, handlingSituation, pictureafter)
    let action = this.frameContext.uiState['action']
    if (action == "LoadAndAdd1" && (rectificationMeasures || handlingSituation || dataarr.data.length > 0)) {
      this.messageService.error("新增时:整改措施/处理情况/整改后图片禁止操作!")
    }
    else {

      console.log(66666)
      this.commandService.execute('rootSaveAndClose1')
    }

  }
}
