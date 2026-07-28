
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/zpgxtqqlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momLowerLimitOperator_ce4c552e_c6wi":"下限值比较符","GridField/momLowerLimitOperator_ce4c552e_c6wi/enumData/0":">","GridField/momLowerLimitOperator_ce4c552e_c6wi/enumData/1":"≥","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/969d5d55-12de-4871-b861-a87cf17a20a5":"主键","QueryScheme/query-scheme-1/969d5d55-12de-4871-b861-a87cf17a20a5/placeHolder":"","QueryScheme/query-scheme-1/e68b5762-4dac-482c-8cda-1a726d0f98fe":"版本","QueryScheme/query-scheme-1/e68b5762-4dac-482c-8cda-1a726d0f98fe/placeHolder":"","QueryScheme/query-scheme-1/0b7fad8e-764f-491e-9d0a-bde8bf0733ca":"线别","QueryScheme/query-scheme-1/0b7fad8e-764f-491e-9d0a-bde8bf0733ca/placeHolder":"","QueryScheme/query-scheme-1/0b7fad8e-764f-491e-9d0a-bde8bf0733ca/control/enumValues/0":"自动线","QueryScheme/query-scheme-1/0b7fad8e-764f-491e-9d0a-bde8bf0733ca/control/enumValues/1":"手工线","QueryScheme/query-scheme-1/db0141e8-bfa4-4f7d-a0c4-c6811ed039c5":"圈数上限值","QueryScheme/query-scheme-1/db0141e8-bfa4-4f7d-a0c4-c6811ed039c5/placeHolder":"","QueryScheme/query-scheme-1/e3f0b36d-0943-49ee-b9a3-2990f00405f3":"圈数范围","QueryScheme/query-scheme-1/e3f0b36d-0943-49ee-b9a3-2990f00405f3/placeHolder":"","QueryScheme/query-scheme-1/cdfae295-6b80-48b6-9505-f81644b96ea0":"上限值比较符","QueryScheme/query-scheme-1/cdfae295-6b80-48b6-9505-f81644b96ea0/placeHolder":"","QueryScheme/query-scheme-1/cdfae295-6b80-48b6-9505-f81644b96ea0/control/enumValues/0":"<","QueryScheme/query-scheme-1/cdfae295-6b80-48b6-9505-f81644b96ea0/control/enumValues/1":"≤","QueryScheme/query-scheme-1/ce4c552e-f3cc-4d2d-aed0-bcc614145017":"下限值比较符","QueryScheme/query-scheme-1/ce4c552e-f3cc-4d2d-aed0-bcc614145017/placeHolder":"","QueryScheme/query-scheme-1/ce4c552e-f3cc-4d2d-aed0-bcc614145017/control/enumValues/0":">","QueryScheme/query-scheme-1/ce4c552e-f3cc-4d2d-aed0-bcc614145017/control/enumValues/1":"≥","QueryScheme/query-scheme-1/c078530b-d8c4-4b48-be4d-6a1e43e698fe":"提前期(h)","QueryScheme/query-scheme-1/c078530b-d8c4-4b48-be4d-6a1e43e698fe/placeHolder":"","QueryScheme/query-scheme-1/a0fca168-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/a0fca168-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/a0fca168-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/a0fca168-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/a0fca168-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/a0fca168-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/a0fca168-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/a0fca168-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/336970f5-4afb-439a-be19-aad9ab232db0":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/336970f5-4afb-439a-be19-aad9ab232db0/placeHolder":"","QueryScheme/query-scheme-1/336970f5-4afb-439a-be19-aad9ab232db0/control/enumValues/true":"true","QueryScheme/query-scheme-1/336970f5-4afb-439a-be19-aad9ab232db0/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"装配工序提前期列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_4508":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_0b7fad8e_cb48":"线别","GridField/momLineType_0b7fad8e_cb48/enumData/0":"自动线","GridField/momLineType_0b7fad8e_cb48/enumData/1":"手工线","momCircleRange_0befeb8f_03fy":"圈数范围","momLeadTime_c078530b_pk3l":"提前期(h)","momCreateEdit_CreatedBy_a0fca168_51dt":"创建人","momCreateEdit_CreatedOn_a0fca168_e3n7":"创建时间","momCreateEdit_LastChangedBy_a0fca168_7kic":"最后修改人","momCreateEdit_LastChangedOn_a0fca168_6u7h":"最后修改时间"}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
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
  transform(key: string, langCode: string, defaultValue?: string) {
    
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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "zpgxtqqlist/" + langCode + ".json";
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
