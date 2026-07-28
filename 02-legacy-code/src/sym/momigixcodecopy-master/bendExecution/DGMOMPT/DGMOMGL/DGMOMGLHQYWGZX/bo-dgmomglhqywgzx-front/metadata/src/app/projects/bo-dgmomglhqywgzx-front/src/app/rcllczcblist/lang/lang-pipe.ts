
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/rcllczcblist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"热处理炉次暂存列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","momHeatTreatmentMethod_424114bd_hm07":"热处理方式","GridField/momHeatTreatmentMethod_424114bd_hm07/enumData/0":"正火","GridField/momHeatTreatmentMethod_424114bd_hm07/enumData/1":"回火","GridField/momHeatTreatmentMethod_424114bd_hm07/enumData/2":"退火","GridField/momHeatTreatmentMethod_424114bd_hm07/enumData/3":"淬火","momHeatTreatmentTime_30799c1f_g3pu":"热处理时间","momEquipmentId_MomEquipmentId_MomEquipmentName_8b45fd0e_jhvf":"设备名称","momFurnaceBatch_7201516a_7xvd":"炉批次","momHeatTreatmentStatus_4907b0cb_wtfh":"热处理状态","GridField/momHeatTreatmentStatus_4907b0cb_wtfh/enumData/0":"热处理中","GridField/momHeatTreatmentStatus_4907b0cb_wtfh/enumData/1":"热处理已完成","GridField/momHeatTreatmentStatus_4907b0cb_wtfh/enumData/2":"暂存","momCompleteTime_858dbebf_e7qv":"热处理完成时间","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","momLayerNumber_fc240c96_5ltg":"热处理层号","momXBKId_e6915b77_o9pq":"在制品Id","momHeatTreatmentNum_faf87fc3_d4ny":"热处理数量","momDispatcherOrderId_8424d199_4wxc":"派工单Id","momStyleNumber_b43136a6_905v":"式样编号","momDispatcherDetailId_aec20be0_tv0b":"派工单详情id","momSpotCheckScreen_619e75ef_kdky":"抽检管屏","GridField/momSpotCheckScreen_619e75ef_kdky/enumData/0":"最顶层管屏","GridField/momSpotCheckScreen_619e75ef_kdky/enumData/1":"中间层管屏","GridField/momSpotCheckScreen_619e75ef_kdky/enumData/2":"最底层管屏","momPosition_a8e7fa98_29oz":"位置","momMaterial_35904f44_2y02":"材质","momSpecifications_3173ac7f_pg0v":"规格","jobNumber_98592b0e_i9ee":"工号","partNumber_da051359_qgq5":"部件号","compNumber_cbb7a312_sn6f":"零件图号","batchNo_eb332936_ohke":"批次号","materialForm_b5b2b4a8_5ir1":"物料形式","isQualified_da2a6143_xn9f":"是否合格","GridField/isQualified_da2a6143_xn9f/enumData/0":"不合格","GridField/isQualified_da2a6143_xn9f/enumData/1":"合格"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "rcllczcblist/" + langCode + ".json";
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
