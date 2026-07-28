import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';
import { DGMOMGLHQYHBJHProxy } from '../models/dgmomglhqyhbjhproxy';
import { of } from 'rxjs';
// 导入VoVariableService
import { BaseDataService, VoVariableService } from '@farris/mobile-command-services';
import { tap, switchMap } from 'rxjs/operators';

@Injectable()
export class BakingPlanWHFrmControllerService {
    constructor(
        private msg: FormMessageService,
        private frameContext: FrameContext,
        private commandService: CommandService,
        private beActionService: BeActionService,
        private proxy: DGMOMGLHQYHBJHProxy

    ) { }


    /**
       * 接收数据
       * @remarks 
       * @returns 
       */
    jsseldata() {
        //别删,之后可能会用
        
    }
    /**
   * 自定义新增
   * @remarks 
   * @returns 
   */
    copy() {
        //获取主表页面选中的数据
        const id = this.frameContext.viewModel.uiState['id'];
        const copyid = this.frameContext.bindingData['id'];
        //调用后端复制的eapi接口
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'copydata';
        const body = {
            id: id,
            copyid: copyid,
            requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe((res) => {
        })
        //赋值给当前的卡片

    }
    /**
* 子表数量打开弹窗
* @remarks 
* @returns 
*/
    sontablenumclick() {
        // //////console.log("子表数量打开弹窗")
        this.commandService.execute("dgmomglhqyhbjhmxcomponentviewmodelopenDialog2", "dgmomglhqyhbjhmx-component")
    }

    /**
     * 保存点击事件
     * @remarks 
     * @returns 
     */
    buttonClick(): any {
        //将烘焙状态更改为未烘焙
        this.frameContext.bindingData.setValue(['momBakingStatus'], 0, true, true)//烘焙状态
        this.commandService.execute("rootviewmodelSaveAndClose1")
    }
    /**
    * 单据时间默认值
    * @remarks 
    * @returns 
    */
    newaddtime(): any {
        //单据时间默认值为今天
        //赋值当前卡片的字段值
        const nowtime = format(new Date(), 'yyyy-MM-dd')//获取当前时间
        this.frameContext.bindingData.setValue(['momTime'], nowtime, true, true);//单据时间
    }

    /**
     * 班组名称帮助前事件
     * @remarks 
     * @returns 
     */
    momTeamGroupMomTeamGroupMomTeamNameLookupPicking(): any {

    }

    /**
        * 烘焙状态下不许编辑
        * @remarks 
        * @returns 
        */
    myedit(momBakingStatus): any {
        // ////////console.log(momBakingStatus)
        if (momBakingStatus == "1") {
            return this.msg.warning("烘焙状态为已烘培不允许编辑!")
        } else {
            this.commandService.execute("Edit1")
        }
    }

    /**
     * 物料名称面板关闭事件
     * @remarks 
     * @returns 
     */
    momMaterialIDMomMaterialIDMomMaterialNameOnHidden(ckid, wlid, childId): any {
        let arr = this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid']);
        // ////////console.log("ckid/wlid", ckid, wlid, arr)
        //调用后端构件

        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'queryavailablestock';
        const body = {
            ckId: ckid,
            wlId: wlid,
            childId: childId,
            requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        let _this = this;
        return action$.pipe(
            tap((response) => {


                //行数据进行赋值
                // ////////console.log("后端返回的可用库存",response.returnValue)
                let linid = response.returnValue.slice(0, 36);
                let resnumber = response.returnValue.slice(37);
                //判断在不在当前行

                let arr = _this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).data;
                arr.map(item => {
                    if (item.id == linid) {
                        _this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'momAvailableStock'], String(resnumber), true, false)
                    }
                })
            })
        )

    }

    /**
     * 模板名称绑定字段值变化后事件
     * @remarks 
     * @returns 
     */
    momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged(storid, templatenameid, mainid): any {
        //过滤物料信息的帮助
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'queryhbjhmx';
        const body = {
            ckId: storid,
            templateId: templatenameid,
            mainId: mainid,
            requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe(() => {
            this.frameContext.repository.updateById(mainid).subscribe((res) => {
                //可用库存
                ////////console.log("可用库存res", res);
                let sontable = this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).data;
                let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData['dgmomglhqyhbjhmxs'])
                for (let i = 0; i < childData.length; i++) {
                    if (childData[i]['id'] == sontable[i]['id']) {
                        childData[i]['momAvailableStock'] = childData[i]['momBy'].split("/")[0]//可用库存
                        childData[i]['momBakedInventory'] = childData[i]['momBy'].split("/")[1]//已烘焙
                    }
                }

            })
        });
        //值改变需要删除子表
        // ////////console.log("storid", storid, "templatenameid", templatenameid)
        // 清空子表
        let id = this.frameContext.bindingData['id'];
        let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById('dgmomglhqyhbjhmx-component').bindingData['dgmomglhqyhbjhmxs']);
        let childIds = childData.map(item => {
            return item['id']
        });
        // ////////console.log("55555", childData, childIds)

        //如果子表有数据再删除
        if (childIds.length > 0) {
            repository.batchRemoveByPath('/' + id + '/dgmomglhqyhbjhmxs', childIds.toString()).subscribe()
        }

    }

    /**
     * 仓库名称绑定字段值变化后事件
     * @remarks 
     * @returns 
     */
    momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged(): any {
        //值改变需要删除卡片的模板名称,子表
        this.frameContext.bindingData.setValue(['momTemplateId', 'MomTemplateId_MomTemplateName'], '', true, true);
        // 清空子表
        const repository = this.frameContext.repository as BefRepository<any>;
        let id = this.frameContext.bindingData['id'];
        let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById('dgmomglhqyhbjhmx-component').bindingData['dgmomglhqyhbjhmxs']);
        let childIds = childData.map(item => {
            return item['id']
        });
        // ////////console.log("55555", childData, childIds)

        //如果子表有数据再删除
        if (childIds.length > 0) {
            repository.batchRemoveByPath('/' + id + '/dgmomglhqyhbjhmxs', childIds.toString()).subscribe()
        }
    }

    /**
     * 仓库名称面板显示前事件
     * @remarks 
     * @returns 
     */
    momWareHouseMomWareHouseMomWarehouseNameBeforeShow(loaduserid): any {
        ////////console.log("获取当前提报人的id", loaduserid)
        const data = { userid: loaduserid ? loaduserid : "" };
        return of({ data: data });
    }

    /**
     * 模板名称面板显示前事件
     * @remarks 
     * @returns 
     */
    momTemplateIdMomTemplateIdMomTemplateNameBeforeShow(storid): any {
        // ////////console.log("99999999999999999999999999999")

        const data = { storid: storid ? storid : "" };
        return of({ data: data });

    }
    /**
     * 自定义初始化仓库
     * @remarks 
     * @returns 
     */
    myloadstore() {
        //   //////console.log("自定义初始化仓库")
        //getckdata
      return   this.commandService.execute("Load1").pipe(switchMap((res: any) => {
            return this.proxy.GetCKData().pipe(switchMap((response) => {
                // this.frameContext.repository.updateById('').subscribe(() => {
                //console.log("438", response)
                //////console.log("this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']",this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']))
                this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData.setValue(['momWareHouse', 'momWareHouse'], response[0].id, true, true)
                this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData.setValue(['momWareHouse', 'momWareHouse_ID'], response[0].id, true, true)
                //momWareHouse_MomWareHouse_MomWarehouseName
                this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData.setValue(['momWareHouse', 'momWareHouse_MomWarehouseName'], response[0].momWarehouseName, true, true)
                //console.log("55", this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData)

                //子表有数据才执行
                if (this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).data.length > 0) {
                    // //////console.log('269',response['returnValue'][0].id,"this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).data",this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).data)
                    // this.componentAfterViewInit(response['returnValue'][0].id)
                    this.commandService.execute("rootComponentAfterViewInit1")
                }
                //获取提报人id
                const userid = this.frameContext.bindingData['momEmployeeID'].momEmployeeID;
                ////console.log("获取提报人idd", userid)
                return this.proxy.GetTeamGroupInfo(userid).pipe(tap((response: any) => {
                    ////////console.log("777777777", response)
                    this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData.setValue(['momTeamGroup', 'momTeamGroup'], response[0].id, true, true)
                    this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData.setValue(['momTeamGroup', 'momTeamGroup_ID'], response[0].id, true, true)
                    this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData.setValue(['momTeamGroup', 'momTeamGroup_MomTeamName'], response[0].momTeamName, true, true)
                })
                )
            })
            )

            // })
        })
        )
    }



    /**
     * 表格组件视图初始化后事件
     * @remarks 
     * @returns 
     */
    componentAfterViewInit(ckid): any {
        let data = this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).data;
        //////console.log("表格组件视图初始化后事件", ckid, data)

        let datas = data.map(val => {
            return {
                gh: val.momProductionOrderId['momProductionOrderId_momJobNumber'],
                bjth: val.momProductionOrderId['momProductionOrderId_momPartsDrawingNumber'],
                ckid: ckid,
                linid: val.id,
                wlid: val.momMaterialID.momMaterialID_ID,//val.momMaterialID['momMaterialID'],
                orderid: val.momProductionOrderId['momProductionOrderId']//生产订单id
            }
        });

        // //////console.log("表格组件视图初始化后事件", datas)
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'queryavailablestockandbaked';
        const body = {
            data: datas,
            requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe((res) => {
            ////////console.log("res", res.returnValue, this);
            let arr = this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).data;
            arr.map((item, index) => {
                // ////////console.log("987456", res.returnValue[item], res.returnValue[index])
                if (item.id == res.returnValue[index].split('/')[0]) {
                    //数量设置为null
                    this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'momAvailableStock'], res.returnValue[index].split('/')[1], true, true);
                    this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'momBakedInventory'], res.returnValue[index].split('/')[2], true, true);
                    this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'dedicatedQuantity'], res.returnValue[index].split('/')[3], true, true);//专用料数量
                    this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'momNumber'], null, true, true);//数量

                }
            })
        });

        //
    }

    /**
     * 数量绑定字段值变化后事件
     * @remarks 
     * @returns 
     */
    momNumberFieldValueChanged(num, hbkc): any {
        //数量-烘焙库存=净需求量
        ////////console.log("数量-烘焙库存=净需求bumber, hbkc量", num, hbkc)
        this.frameContext.bindingData.setValue(['dgmomglhqyhbjhmxs', "momNetRequirement"], (num - hbkc).toFixed(2), true, true)
        ////////console.log(this.frameContext,(num - hbkc).toFixed(2));
    }

    /**
     * 自定义保存点击事件
     * @remarks 
     * @returns 
     */
    toolBarItemClick(mainid, a, b, c): any {
        let flag1, flag2, flag3;//flag1 专用料字段存在 数量大于它报错 flag2 数量小于已烘焙库存
        //子表没有数据不可以保存
        //////console.log("自定义保存点击事件",)
        let arrlen = this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).selections;
        if (arrlen.length < 1) {
            return this.msg.error("子表未添加焊材,不可保存!")
        } else {
            //调用系统保存方法
            this.commandService.execute("Save1").subscribe(() => {
                const repository = this.frameContext.repository as BefRepository<any>;
                const requestInfo = repository.restService.buildRequestInfo();
                //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
                const actionUri = 'batchmigrationtasknew';
                const body = {
                    mainId: mainid,
                    requestInfo: requestInfo
                }
                const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
                action$.subscribe(() => {
                    // this.frameContext.repository.updateById(mainid).subscribe(() => {
                    this.commandService.execute("rootviewmodelClose1")
                    // })
                })
            });
        }
        // //有了专用料数量后 数量需要小于专用料数量
        // //数量需要小于已烘焙库存
        // let checkDATA = this.frameContext.appContext.componentManager.get(['dgmomglhqyhbjhmx-component', 'dataGrid_dgmomglhqyhbjhmx']).selections;
        // flag1 = checkDATA.some(item => { return item.data.dedicatedQuantity && item.data.momNumber > item.data.dedicatedQuantity })
        // flag2 = checkDATA.some(item => { return item.data.momNumber > item.data.momBakedInventory })
        // flag3 = checkDATA.some(item => { return item.data.momNumber == 0 })
        // //////console.log("数量需要小于专用料数量", flag1, "数量需要小于已烘焙库存", flag2)
        // // if (flag3) {
        // //     return this.msg.error("数量不能小于或者等于0!");
        // // }
        // // else if (flag1 || flag2) {
        // //     return this.msg.error("数量不能大于专用料数量和已烘焙库存,请检查!");
        // // }
        // // else {

    }

    // }

    /**
     * 工号清除事件
     * @remarks 
     * @returns 
     */
    momProductionOrderIdMomProductionOrderIdmomJobNumberClear(): any {
        // //////console.log(this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData)
        //清除
        // momNetRequirement 净需求量
        // momBakedInventory 已烘焙库存
        // dedicatedQuantity 专用料数量
        // momAvailableStock 可用库存
        this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'momNetRequirement'], null, true, true);//净需求量
        this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'momBakedInventory'], null, true, true);//已烘焙库存
        this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'momAvailableStock'], null, true, true);//可用库存
        this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'dedicatedQuantity'], null, true, true);//专用料数量
        this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData.setValue(['dgmomglhqyhbjhmxs', 'momNumber'], null, true, true);//数量
        // //////console.log("----",this.frameContext.appContext.frameContextManager.getFrameContextById("dgmomglhqyhbjhmx-component").bindingData)

    }

    /**
     * 物料编码面板打开事件
     * @remarks 
     * @returns 
     */
    momMaterialIDMomMaterialIDMomMaterialCodeOnShown(ckId): any {
        // this.frameContext.viewModel.uiState['lineid'] = landId;
        // this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("ckId", ckId);
        //设置变量
        // //////console.log("ckId", ckId)
        //后端设置的是帮助上的vo
        const data = { org: ckId ? ckId : "" };
        return of({ showDialog: true, data: data });

    }

    /**
     * 按钮点击事件2
     * @remarks 
     * @returns 
     */
    toolBarItemClick2(): any {
        //////console.log(5555)
    }

  
}
