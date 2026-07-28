import { Injectable } from '@angular/core';
import { BeActionService, FormLoadingService, ListDataService,CommandService } from '@farris/command-services';
import { FrameContext } from '@farris/devkit';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { map, switchMap } from 'rxjs/operators'

@Injectable()
export class DGMOMGLSYMBZGLGLYHFormFrmControllerService {
  constructor(
    private beActionService: BeActionService,
    private frameContext: FrameContext,
     private commandService: CommandService,
    private formLoadingService: FormLoadingService,
    private listDataService: ListDataService
  ) { }
  

  /**
*init
* @remarks 
* @returns 
*/
  init() {

    var finalFilters = "[]";
    var sort = "";
    // #将分页参数加上
    let pagesize = 500;
    let pageIndexnow = this.frameContext.bindingData.pagingInfo.pageIndex;
    let pageIndex = this.frameContext.uiState['page2'];
    let rrrr;
    if (!pageIndexnow || pageIndexnow == "undefined") {
      pageIndex = 1;
      //判断是否初次进来
      //   this.listDataService.query(finalFilters, sort, null, 1).subscribe((res2 => {
      //     this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMBZGLGLYHForm-swr5-component_dgmomglsymbzglglyhform_multi-select-component").getVirtualRootFrameContext().uiState.setPropertyValue("pagetotal", Math.ceil(res2.length / 500));
      //     this.frameContext.bindingData.setValue(['pagestotal'], Math.ceil(res2.length / 500), true, true)


      //     rrrr = Math.ceil(res2.length / 500);
      //     sessionStorage.setItem('totalnumpage', rrrr);
      //     //console.log("判断是否初次进来res2", res2.length, this.frameContext, sessionStorage.getItem('totalnumpage'))

      //     return this.listDataService.query(finalFilters, sort, pagesize, pageIndex).subscribe((res => {
      //       // //console.log("res", res)
      //       this.frameContext.bindingData.setValue(['pagestotal'], sessionStorage.getItem('totalnumpage'), true, true)
      //     }))
      //   }))


      // } else {


      //   //console.log("pageIndexnow", pageIndexnow, "pagesize", pagesize, "pageIndex", pageIndex)
      //   return this.listDataService.query(finalFilters, sort, pagesize, pageIndex).subscribe((res => {
      //     // //console.log("res", res)
      //     this.frameContext.bindingData.setValue(['pagestotal'], sessionStorage.getItem('totalnumpage'), true, true)

      //   }))
    }

  }
  /**
   * addActEmployee
   * @remarks 
   * @returns 
   */
  addActEmployee() {
    const restService = this.beActionService.getRestService();
    ////console.log(restService);
    //主表和子表的id‘’
    //  const hh=this.frameContext 
    //   const varName = this.frameContext.viewModel;
    //   const varName2= this.frameContext.viewModel.uiState;
    //   const varName3= this.frameContext.viewModel.uiState['employeeIds'];

    // ////console.log(varName,varName2,varName3)
    //默认选的弹框第一条数据
    const currentid = this.frameContext.root.bindingData["id"];
    //const currentid = this.frameContext.bindingData["id"];
    const employeeIds = this.frameContext.uiState["employeeIds"].toString();
    ////console.log("currentid==================================" + currentid);
    ////console.log("employeeIds==================================" + employeeIds);
    const body = {
      requestInfo: restService.buildRequestInfo(), //注意是小写
      employeeIds: employeeIds,
      actId: currentid
    };
    const actionUri = 'addemployees';//这里的值填写的是eapi的URI末尾的值
    this.formLoadingService.show();//显示加载数据图标
    const repository = this.frameContext.repository as BefRepository<any>;
    //调用vo上自定义动作
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    return action$.pipe(switchMap(() => {
      this.formLoadingService.hide();//隐藏加载数据图标
      return this.frameContext.repository.updateById(currentid);//更新当前数据，此处是更新一条数据，如果不是主从数据不需要这样写，如果是列表，可以调用load进行数据刷新。
    })).subscribe(()=>{
      this.commandService.execute("multiselectcomponentviewmodelClose1")
    })
  }


  /**
   * 翻页绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  onNumberChange(): any {
    // //console.log("e", this.frameContext.uiState['page2'])
    this.init()
  }

}


