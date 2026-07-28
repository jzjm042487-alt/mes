import { Injectable } from '@angular/core';
import { BefRepository, RequestInfo, ResponseInfo } from '@farris/bef';
import { BeActionService } from '@farris/command-services';
import { tap } from 'rxjs/operators';
import { Repository, FrameContext, Change } from '@farris/devkit';
import { FormMessageService, FormLoadingService, FormNotifyService } from '@farris/command-services';
@Injectable()
export class DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service {
  constructor(private frameContext: FrameContext,
    private beActionService: BeActionService,
    private msgService: FormMessageService) { }

  /**
   * 翻页666
   * @remarks 
   * @returns 
   */
  onNumberChange(): any {
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    // const actionUri = 'query';
        let body= { dataChange: [], variableChange: null }
    const jsonObj = {"FilterConditions":[],"SortConditions":[],"IsUsePagination":true,"Pagination":{"PageIndex":1,"PageSize":100,"PageCount":null,"TotalCount":null}}
     // 将JSON对象转换为JSON字符串  
      var jsonStr = JSON.stringify(jsonObj);

      // 使用encodeURIComponent将JSON字符串进行URL编码  
      var urlEncodedStr = encodeURIComponent(jsonStr);
    // const action$ = this.beActionService.executeAction(actionUri, 'PUT', null, null, body);
    // return action$.pipe(
    //   tap((responseInfo: ResponseInfo) => {
    //   console.log("6666",responseInfo)
    //   }
    //   ))
    const url = `/api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzglrylist_frm/extension/query?entityFilter=%7B%22FilterConditions%22:[],%22SortConditions%22:[],%22IsUsePagination%22:true,%22Pagination%22:%7B%22PageIndex%22:1,%22PageSize%22:100,%22PageCount%22:0,%22TotalCount%22:0%7D%7D`;
    let res = fetch(url, { body:JSON.stringify(body), method: "put", headers: { 'Content-Type': 'application/json' } }).then(response => response.json())
      .then(data => {
        console.log("请求数据", data)

      })
  }
}