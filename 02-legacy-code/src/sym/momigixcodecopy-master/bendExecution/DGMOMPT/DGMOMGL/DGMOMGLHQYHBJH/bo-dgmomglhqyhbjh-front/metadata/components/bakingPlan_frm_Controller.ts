import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';
import { of } from 'rxjs';
import { tap, switchMap } from 'rxjs/operators';

@Injectable()
export class BakingPlanFrmControllerService {
  constructor(
    private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService
  ) { }
  /**
   * 复制点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    const _this = this;
    //1.校验当前是否选中数据，假如未选中数据，则进行错误提示“当前未进行数据选中，请选中一条数据后进行编辑”

    // 2.校验当前是否选中多个单据编号数据，假如选中多个单据编号数据则进行错误提示“当前选中多条数据，请选择一条数据后进行修改”

    // 执行后：新增并复制单据所有数据，除去单据编号，时间需要更新//到弹窗页面调用构件eapi
    const repository = this.frameContext.repository as BefRepository<any>;
    const selectdata = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid'])
    if (selectdata.selections.length == 0) {
      this.messageService.warning("当前未进行数据选中，请选中一条数据后进行复制!")
    } else if (selectdata.selections.length > 1) {
      this.messageService.warning("当前选中多条数据，请选择一条数据后进行修改!")
    } else {
      this.commandService.execute("rootviewmodelopenDialog3", "root-component")

    }
  }

  /**
  * myclick
  * @remarks 
  * @returns 
  */
  myclick(state) {
    // 复选框选择一行进入编辑界面

    // 条件：状态已烘培不允许编辑
    ////console.log("state", state)
    if (state == 1 || state == '1') {
      this.messageService.warning("状态已烘培不允许编辑!")
    } else if (state == 0 || state == '0') {
      this.commandService.execute("rootviewmodelopenDialog2")
    }

  }

  /**
 * 自定义调用弹窗
 * @remarks 
 * @returns 
 */
  mymethod(method, state, component, grid): any {
    ////console.log("调用的方法")
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get([component, grid])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择一条数据进行操作!")
    }
    //获取当前选中的多行数据,只能选择一条进行操作
    //判断条件进行跳转
    else if (selectdata > 1) {
      return this.messageService.warning("只能选择一条数据进行操作!")
    } else if (method == "rootviewmodelopenDialog2") {
      this.myclick(state)
    }
    else {
      this.commandService.execute(method)
    }

  }

  /**
   * 批量生产移库任务点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //获取当前选中的数据的id
    const selectrowids = this.frameContext.appContext.componentManager.get(["left-data-grid-component", "left-data-grid"])["checkedRows"];
    ////console.log("主表选中行", selectrowids)


    if (selectrowids.length == 0) {
      return this.messageService.info("请选择你要操作的数据!")
    } else {
      let ids = selectrowids.map(val => {
        return val.id
      })
      ////console.log("主表选中行ids", ids)
      let res = selectrowids.some(val => {
        return val.data.momBakingStatus == 1
      })
      if (res) {
        return this.messageService.error("烘焙状态为已烘焙不可以进行移库操作！")
      } else {
        //调用构件
        //调用后端复制的eapi接口
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'batchmigrationtask';
        const body = {
          ids: ids,
          requestInfo: requestInfo,
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        return action$.pipe(
          tap((requestInfo: ResponseInfo) => {
            //调用主表刷新
            this.commandService.execute("rootviewmodelLoad1")
            this.messageService.info("移库成功")

          })
        )
      }


    }
  }

  /**
   * 删除点击事件3
   * @remarks 
   * @returns 
   */
  toolBarItemClick3(): any {
    //判断选中的数据里面有没有已经烘焙的,有就不可已删除
    let datas = this.frameContext.appContext.componentManager.get(["left-data-grid-component", "left-data-grid"])["checkedRows"];
    datas.map(item => {
      if (item.momBakingStatus == 1) {
        return this.messageService.error("已烘焙的数据不可以删除!")
      } else {
        this.commandService.execute("left-data-grid-component", "leftdatagridcomponentviewmodelRemoveRows1")
      }
    })
  }


  /**
   * 烘焙撤回点击事件4
   * @remarks 
   * @returns 
   */
  toolBarItemClick4(): any {


    let datas = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid']).checkedRows;
    // //console.log("datas", datas)
    let backflag = datas.some(item => {
      if (item.data.momBakingStatus == 0) {
        return false
      } else {
        return true
      }
    })
    ////console.log("backflag", backflag)
    // if (datas.length < 1) {
    //   return this.messageService.error("请选择主表要撤回的数据!")
    // }
    if (backflag) {
      return this.messageService.error("只能撤回未烘焙的数据!")
    } else {
      //
      //选中的主表和子表id
      //找到总的主表数据
      let arr1 = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid']).checkedRows;
      let arrson = this.frameContext.appContext.componentManager.get(['right-data-grid-component', 'right-data-grid']).data;
      let arr2 = [];
      arr1.forEach((mainObj) => {
        // //console.log("mainObj", mainObj,"arrson",arrson)
        // 遍历mainObj的list数组  
        // let arrs = mainObj.data.dgmomglhqyhbjhmxs;
        ////console.log("arrs", arrs)
        if (arrson.length > 0) {
          ////console.log("mainObj.data.dgmomglhqyhbjhmxs", mainObj.data.dgmomglhqyhbjhmxs)
          arrson.forEach((subObj) => {
            //console.log("mainObj", mainObj, "subObj", subObj)
            // 检查subObj的parentid是否与mainObj的id匹配  
            if (subObj.parentID == mainObj.id) {
              // 如果匹配，则创建一个新对象并推入arr2  
              arr2.push({ mainid: mainObj.id, sonid: subObj.id, jxql: subObj.momNetRequirement });
            }
          })
        }
      })
      // //console.log("arr1", arr1,"arr2", arr2)
      //调用后端接口
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'withdrawaltransfertask';
      const body = {
        datas: arr2,
        requestInfo: requestInfo,
      }
      // const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      // action$.subscribe((res) => {
      //   this.frameContext.repository.updateById('').subscribe(() => {
      //     ////console.log("666666666666", res)
      //     this.messageService.info("撤回成功!");

      //     this.commandService.execute("LoadNavList1", "left-data-grid-component")

      //   })
      // })
      const _this=this
      //6636
      return this.messageService.confirm("是否确认撤回?").pipe(
        switchMap((value) => {
          if (value) {

            const action$ = _this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
            return action$.pipe(
              switchMap(() => {
                return _this.frameContext.repository.updateById('').pipe(
                  tap(() => {
                    _this.messageService.info("撤回成功!");
                    _this.commandService.execute("LoadNavList1", "left-data-grid-component")
                  })
                )
              })
            )
          } else {
            _this.messageService.info("已取消撤回!");
          }
          return of({})

        }
        )
      )
    }


  }
  /**
    * 烘焙撤回点击事件4
    * @remarks 
    * @returns 
    */
  toolBarItemClick5(): any {


    // let datas =this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid']).checkedRows;
    // // //console.log("datas", datas)
    // let backflag = datas.some(item => {
    //   if (item.data.momBakingStatus == 0) {
    //     return false
    //   } else {
    //     return true
    //   }
    // })
    // ////console.log("backflag", backflag)
    // if (datas.length < 1) {
    //   return this.messageService.error("请选择主表要撤回的数据!")
    // }
    // if (backflag) {
    //   return this.messageService.error("只能撤回未烘焙的数据!")
    // } else {
    //   //
    //   //选中的主表和子表id
    //   //找到总的主表数据
    //   let arr1 = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid']).checkedRows;
    //   let arr2 = [];
    //   arr1.forEach((mainObj) => {
    //     //console.log("mainObj", mainObj)
    //     // 遍历mainObj的list数组  
    //     // let arrs = mainObj.data.dgmomglhqyhbjhmxs;
    //     ////console.log("arrs", arrs)
    //     if (mainObj.data.dgmomglhqyhbjhmxs.length != 0) {
    //       ////console.log("mainObj.data.dgmomglhqyhbjhmxs", mainObj.data.dgmomglhqyhbjhmxs)
    //       mainObj.data.dgmomglhqyhbjhmxs.forEach((subObj) => {
    //         //console.log("subObj", subObj,"mainObj",mainObj)
    //         // 检查subObj的parentid是否与mainObj的id匹配  
    //         if (subObj.parentID == mainObj.id) {
    //           // 如果匹配，则创建一个新对象并推入arr2  
    //           arr2.push({ mainid: mainObj.id, sonid: subObj.id });
    //         }
    //       })
    //     }
    //   })
    //   //console.log("arr1", arr1, arr2)
    //   //调用后端接口
    //   const repository = this.frameContext.repository as BefRepository<any>;
    //   const requestInfo = repository.restService.buildRequestInfo();
    //   //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    //   const actionUri = 'withdrawaltransfertask';
    //   const body = {
    //     datas: arr2,
    //     requestInfo: requestInfo,
    //   }
    //   const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    //   action$.subscribe((res) => {
    //     this.frameContext.repository.updateById('').subscribe(() => {
    //       ////console.log("666666666666", res)
    //       this.messageService.info("撤回成功!");
    //       // this.commandService.execute("rootviewmodelLoad1")
    //       this.commandService.execute("LoadNavList1","left-data-grid-component")

    //     })
    //   })
    // }
  }
}
