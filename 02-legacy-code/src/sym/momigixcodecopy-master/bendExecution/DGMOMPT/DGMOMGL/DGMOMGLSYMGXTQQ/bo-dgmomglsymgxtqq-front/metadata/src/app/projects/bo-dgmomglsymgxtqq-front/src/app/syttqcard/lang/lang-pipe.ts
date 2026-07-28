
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/syttqcard/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momMaterialnew_05611271_zj05/editor/TextBox/momMaterialnew_05611271_liex/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"水压工序提前期维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-apag":"批量编辑","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_05611271_zj05":"材质","GridField/momMaterialnew_05611271_zj05/editor/momMaterialnew_05611271_liex":"材质","GridField/momMaterialnew_05611271_zj05/editor/LookupEdit/momMaterialnew_05611271_liex/placeHolder":"","GridField/momMaterialnew_05611271_zj05/editor/LookupEdit/momMaterialnew_05611271_liex/dialogTitle":"","momLowerLimitWallThickness_600f3bf3_4lq0":"壁厚下限值","GridField/momLowerLimitWallThickness_600f3bf3_4lq0/editor/momLowerLimitWallThickness_600f3bf3_br04":"壁厚下限值","GridField/momLowerLimitWallThickness_600f3bf3_4lq0/editor/NumberSpinner/momLowerLimitWallThickness_600f3bf3_br04/placeHolder":"","momLowerLimitOperator_58f7786b_u3o3":"壁厚下限值比较符","GridField/momLowerLimitOperator_58f7786b_u3o3/enumData/0":">","GridField/momLowerLimitOperator_58f7786b_u3o3/enumData/1":"≥","momUpperLimitWallThickness_efb1b799_c1bs":"壁厚上限值","GridField/momUpperLimitWallThickness_efb1b799_c1bs/editor/momUpperLimitWallThickness_efb1b799_sd1k":"壁厚上限值","GridField/momUpperLimitWallThickness_efb1b799_c1bs/editor/NumberSpinner/momUpperLimitWallThickness_efb1b799_sd1k/placeHolder":"","momUpperLimitOperator_f4653c50_ro6s":"壁厚上限值比较符","GridField/momUpperLimitOperator_f4653c50_ro6s/enumData/0":"<","GridField/momUpperLimitOperator_f4653c50_ro6s/enumData/1":"≤","momLeadTime_f7819cea_cngl":"提前期(h)","GridField/momLeadTime_f7819cea_cngl/editor/momLeadTime_f7819cea_utl7":"提前期(h)","GridField/momLeadTime_f7819cea_cngl/editor/NumberSpinner/momLeadTime_f7819cea_utl7/placeHolder":""}};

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
          const versionKey = "syttqcard/" + langCode + ".json";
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
