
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/jcgxttqwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"接长工序提前期维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-vm64":"批量编辑","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_36124a21_tvpf":"线别","GridField/momLineType_36124a21_tvpf/enumData/0":"自动线","GridField/momLineType_36124a21_tvpf/enumData/1":"手工线","momProcesCate_763063ec_xjoc":"加工类别","GridField/momProcesCate_763063ec_xjoc/enumData/0":"机焊","GridField/momProcesCate_763063ec_xjoc/enumData/1":"手氩","momLowerLimitWallThickness_e3213836_np5m":"壁厚下限值","GridField/momLowerLimitWallThickness_e3213836_np5m/editor/momLowerLimitWallThickness_e3213836_xvi0":"壁厚下限值","GridField/momLowerLimitWallThickness_e3213836_np5m/editor/NumberSpinner/momLowerLimitWallThickness_e3213836_xvi0/placeHolder":"","momLowerLimitOperator_db45706d_dw68":"壁厚下限值比较符","GridField/momLowerLimitOperator_db45706d_dw68/enumData/0":">","GridField/momLowerLimitOperator_db45706d_dw68/enumData/1":"≥","momUpperLimitWallThickness_4c974a18_9jkr":"壁厚上限值","GridField/momUpperLimitWallThickness_4c974a18_9jkr/editor/momUpperLimitWallThickness_4c974a18_u3xd":"壁厚上限值","GridField/momUpperLimitWallThickness_4c974a18_9jkr/editor/NumberSpinner/momUpperLimitWallThickness_4c974a18_u3xd/placeHolder":"","momUpperLimitOperator_4570d2ff_s0s2":"壁厚上限值比较符","GridField/momUpperLimitOperator_4570d2ff_s0s2/enumData/0":"<","GridField/momUpperLimitOperator_4570d2ff_s0s2/enumData/1":"≤","momLeadTime_80431e2e_fvlz":"提前期(h)","GridField/momLeadTime_80431e2e_fvlz/editor/momLeadTime_80431e2e_b932":"提前期(h)","GridField/momLeadTime_80431e2e_fvlz/editor/NumberSpinner/momLeadTime_80431e2e_b932/placeHolder":""}};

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
          const versionKey = "jcgxttqwh/" + langCode + ".json";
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
