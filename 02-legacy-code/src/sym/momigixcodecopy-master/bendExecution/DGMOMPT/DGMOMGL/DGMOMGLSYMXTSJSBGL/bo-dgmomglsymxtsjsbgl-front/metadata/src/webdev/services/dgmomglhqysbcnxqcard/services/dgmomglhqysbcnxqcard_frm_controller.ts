import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
@Injectable()
export class DGMOMGLHQYSBCNXQCardFrmControllerService {
    constructor(
        private frameContext: FrameContext, private beActionService: BeActionService,
        private commandService: CommandService,
        private messageService: FormMessageService) { }
    /**
    * 自定义加载
    * @remarks 
    * @returns 
    */
    initData() {
        //组织信息这里用不上
        // var sysorgid = this.frameContext.uiState['sysOrgID'];
        // var sysorgName = this.frameContext.uiState['sysOrgName'];
        //获取主表的id就是子表的父id
        var myParentID = this.frameContext.uiState['ParentIDMy'];
        console.log("myParentID", myParentID)
        if (this.frameContext.bindingData) {
            this.frameContext.bindingData.setValue(['parentID'], myParentID);
        }
        //获取主表的设备名字,设备编码
        var mainTableCode = this.frameContext.uiState['mainTableCode'];
        var mainTableName = this.frameContext.uiState['mainTableName'];
        //赋值给弹窗卡片
        //获取当前卡片对应的值
        const bindingData = this.frameContext.bindingData;
        // 获取当前FrameComponent的UI层绑定的BindingList的当前行对象（一个BindingObject对象）
        const mominfoCode = bindingData.list.currentItem['mominfoCode']
        const mominfoName = bindingData.list.currentItem['momInfoName']

        console.log(33, mainTableCode, mainTableName, mominfoCode, mominfoName)
        //把值赋给当前卡片
        bindingData.setValue(['mominfoCode'], mainTableCode, true, true);
        bindingData.setValue(['momInfoName'], mainTableName, true, true);
        //获取表的id//子表组件的id
        // var sonIDMy = this.frameContext.uiState['SonIDMy'];
        // console.log(51,sonIDMy)
    }

    /**
   * 保存前赋值状态
   * @remarks 
   * @returns 
   */
    beforeSave(): any {

        this['context'].frameContext.bindingData.momBy1 = this['context'].frameContext.uiState.momBy1
        this.commandService.execute('rootviewmodelSaveAndClose1');

    }
}
