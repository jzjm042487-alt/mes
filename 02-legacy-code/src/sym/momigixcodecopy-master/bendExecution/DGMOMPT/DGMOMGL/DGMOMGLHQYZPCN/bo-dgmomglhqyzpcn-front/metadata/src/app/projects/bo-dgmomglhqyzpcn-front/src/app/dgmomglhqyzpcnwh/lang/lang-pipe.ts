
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyzpcn-front/dgmomglhqyzpcnwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"toolBarItem-1rbx":"按钮","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"装配产能维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_8fa3ae25_5lgd":"线别","GridField/momLineType_8fa3ae25_5lgd/enumData/0":"自动线","GridField/momLineType_8fa3ae25_5lgd/enumData/1":"手工线","momLowerLimitTurns_e3275c16_bc0h":"圈数下限值","GridField/momLowerLimitTurns_e3275c16_bc0h/editor/momLowerLimitTurns_e3275c16_4d1b":"圈数下限值","GridField/momLowerLimitTurns_e3275c16_bc0h/editor/NumberSpinner/momLowerLimitTurns_e3275c16_4d1b/placeHolder":"","momLowerLimitOperator_d84d1f48_3ain":"下限值比较符","GridField/momLowerLimitOperator_d84d1f48_3ain/enumData/0":"＞","GridField/momLowerLimitOperator_d84d1f48_3ain/enumData/1":"≥","momUpperLimitTurns_fbd0cf93_6l0h":"圈数上限值","GridField/momUpperLimitTurns_fbd0cf93_6l0h/editor/momUpperLimitTurns_fbd0cf93_4gww":"圈数上限值","GridField/momUpperLimitTurns_fbd0cf93_6l0h/editor/NumberSpinner/momUpperLimitTurns_fbd0cf93_4gww/placeHolder":"","momUpperLimitOperator_56edd71c_q7ul":"上限值比较符","GridField/momUpperLimitOperator_56edd71c_q7ul/enumData/0":"＜","GridField/momUpperLimitOperator_56edd71c_q7ul/enumData/1":"≤","momWeldingScreensNumber_bad21c06_0jdf":"7跨装焊屏数","GridField/momWeldingScreensNumber_bad21c06_0jdf/editor/momWeldingScreensNumber_bad21c06_e03t":"7跨装焊屏数","GridField/momWeldingScreensNumber_bad21c06_0jdf/editor/NumberSpinner/momWeldingScreensNumber_bad21c06_e03t/placeHolder":"","momSingleScreenTime_f9ab15d1_y1li":"单屏组装时间(s)","GridField/momSingleScreenTime_f9ab15d1_y1li/editor/momSingleScreenTime_f9ab15d1_j3cq":"单屏组装时间(s)","GridField/momSingleScreenTime_f9ab15d1_y1li/editor/NumberSpinner/momSingleScreenTime_f9ab15d1_j3cq/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyzpcn-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyzpcnwh/" + langCode + ".json";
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
