import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';

@Injectable()
export class EndbakinTimeFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }


  /**endTime
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  buttonClick(endTime, arrtime, reachTempTime, actualMaxTemp, actualMinTemp): any {
    //  console.log("endTime,reachTempTime,actualMaxTemp,actualMinTemp",endTime, reachTempTime, actualMaxTemp, actualMinTemp);
    let diffDate;
    let startTime = this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_data-grid-component").bindingData['momStartBakingTime'];
    let myDate1 = new Date(startTime); //开始烘焙时间
    let myDate2 = new Date(endTime); //结束烘焙时间
    let myDate3 = new Date(arrtime); //达到温度时间时间
    diffDate = myDate2.getTime() - myDate1.getTime();
    if (myDate1 && myDate2 && diffDate < 0) {
      return this.messageService.error("结束烘焙时间不能早于开始烘焙时间!");
    } else if (myDate2 && myDate3 !== null && (myDate3.getTime() - myDate2.getTime() > 0)) {
      return this.messageService.error("达到温度时间不能晚于完成烘焙时间!");
    } else {
      //烘机管理的主表id
      let mainid = this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData['id'];
      //库存明细列表的ids
      let kcmxIds = this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_data-grid-component").bindingData.list['innerList']._tail.array.map(val => { return val.id })
      // console.log("all3",endTime,mainid,kcmxIds);

      if (mainid && kcmxIds && endTime) {
        //调用后端构件
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'endbakingtime';
        const body = {
          mainid: mainid,
          kcmxIds: kcmxIds,
          endTime: endTime,
          reachTempTime: reachTempTime,
          actualMaxTemp: actualMaxTemp,
          actualMinTemp: actualMinTemp,
          requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe(() => {
          this.frameContext.repository.updateById('').subscribe(() => {
            this.messageService.info("修改成功!");
            this.commandService.execute("rootviewmodelClose1")
            this.commandService.execute("Filter1", "root-component")
          })
        })
      } else {
        this.messageService.error("请检查数据是否填写完整!")
      }
    }


  }

  /**
   * 自定义加载
   * @remarks 
   * @returns 
   */
  buttonClick2(): any {
    // console.log("66666")
    // this.commandService.execute("rootviewmodelClose1")
this.commandService.execute("rootviewmodelLoad1").subscribe(
  ()=>{
  let nowdatetime = new Date();
    // console.log(nowdatetime)

    let strdate = nowdatetime;
    // console.log(strdate, "格式化后的时间",this.convertStandardDateToReadableFormat(strdate))

    if (this.frameContext.appContext.frameContextManager.getFrameContextById("EndbakinTime-l588-component_endbakintime_basic-form-component").bindingData['momEndBakingTime'] == '' || this.frameContext.appContext.frameContextManager.getFrameContextById("EndbakinTime-l588-component_endbakintime_basic-form-component").bindingData['momEndBakingTime'] == null) {
      this.frameContext.appContext.frameContextManager.getFrameContextById("EndbakinTime-l588-component_endbakintime_basic-form-component").bindingData['momEndBakingTime'] = this.convertStandardDateToReadableFormat(strdate)
    }
  }
)
  
  }

  /**
   * 日期转换
   * @remarks 
   * @returns 
   */
  convertStandardDateToReadableFormat(standardDate) {
    const date = new Date(standardDate);
    const year = date.getFullYear();
    const month = (date.getMonth() + 1).toString().padStart(2, '0');
    const day = date.getDate().toString().padStart(2, '0');
    const hours = date.getHours().toString().padStart(2, '0');
    const minutes = date.getMinutes().toString().padStart(2, '0');
    const seconds = date.getSeconds().toString().padStart(2, '0');
    return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
  }
}
