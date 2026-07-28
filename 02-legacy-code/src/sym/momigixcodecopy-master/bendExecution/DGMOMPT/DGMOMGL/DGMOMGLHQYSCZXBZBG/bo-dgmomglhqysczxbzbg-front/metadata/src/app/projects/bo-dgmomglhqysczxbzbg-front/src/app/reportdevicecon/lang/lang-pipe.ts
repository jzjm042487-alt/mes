
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/reportdevicecon/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"binBarCode_5f949896_1eyl":"料箱条码","TextBox/binBarCode_5f949896_1eyl/placeHolder":"","binBarType_89a84244_ajwn":"料箱类型","TextBox/binBarType_89a84244_ajwn/placeHolder":"","loadingQuantity_75d8f070_cg0r":"装箱量","TextBox/loadingQuantity_75d8f070_cg0r/placeHolder":"","actualReport_a7ba1347_qyrh":"实际报工","TextBox/actualReport_a7ba1347_qyrh/placeHolder":"","button-cancel":"取消","uuid_7002128c_k440":"随机唯一数标识","TextBox/uuid_7002128c_k440/placeHolder":"","uuid_15839eb7_92i4":"数据标识","TextBox/uuid_15839eb7_92i4/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"报工设备确认","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"确认","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"报工设备确认","Section/basic-form-section/subTitle":"","basic-form-layout":"","productionLineInfo_ecbc306f_cp03":"产线信息","TextBox/productionLineInfo_ecbc306f_cp03/placeHolder":"","productionLineName_375c4167_dp5h":"产线名称","TextBox/productionLineName_375c4167_dp5h/placeHolder":"","productionLineId_fe15a0d6_jpn7":"产线编号","TextBox/productionLineId_fe15a0d6_jpn7/placeHolder":"","momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_lfb6":"项目名称","TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_lfb6/placeHolder":"","momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_712v":"工号","TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_712v/placeHolder":"","momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_yscc":"部件名称","TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_yscc/placeHolder":"","momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_3b2h":"部件图号","TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_3b2h/placeHolder":"","momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_oe2q":"零件名称","TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_oe2q/placeHolder":"","momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_anuz":"零件图号","TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_anuz/placeHolder":"","executeProcess_48bf4863_kz2t":"执行工序","TextBox/executeProcess_48bf4863_kz2t/placeHolder":"","momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_0ij7":"计划数量","NumberSpinner/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_0ij7/placeHolder":"","momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_79pm":"已报数量","NumberSpinner/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_79pm/placeHolder":"","reportingEquipment_d0639be3_524e":"设备报工","NumberSpinner/reportingEquipment_d0639be3_524e/placeHolder":"","momCompletedQuantNo_142ffdd9_8v1c":"实际报工","TextBox/momCompletedQuantNo_142ffdd9_8v1c/placeHolder":"","momBinBarCode_f49fab7f_w4wn":"料箱条码","TextBox/momBinBarCode_f49fab7f_w4wn/placeHolder":"","uuid_15839eb7_pmk6":"数据标识","TextBox/uuid_15839eb7_pmk6/placeHolder":""}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "reportdevicecon/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
