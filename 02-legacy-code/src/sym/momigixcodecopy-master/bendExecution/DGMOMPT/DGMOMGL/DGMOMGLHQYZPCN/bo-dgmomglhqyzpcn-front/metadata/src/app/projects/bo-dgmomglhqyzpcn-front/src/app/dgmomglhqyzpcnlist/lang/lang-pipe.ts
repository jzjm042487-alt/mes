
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyzpcn-front/dgmomglhqyzpcnlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momLowerLimitTurns_8e3fb05f_e0f7":"圈数下限值","momWallThicknessRange_67156b7c_dmk1":"圈数范围","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/b47f43ff-f18e-4b6e-9a80-2afffa80029a":"主键","QueryScheme/query-scheme-1/b47f43ff-f18e-4b6e-9a80-2afffa80029a/placeHolder":"","QueryScheme/query-scheme-1/bb83228f-be98-4cf8-98e6-053cc4ad57da":"版本","QueryScheme/query-scheme-1/bb83228f-be98-4cf8-98e6-053cc4ad57da/placeHolder":"","QueryScheme/query-scheme-1/8e3fb05f-603a-48f8-b4dd-3820ebd444b2":"圈数下限值","QueryScheme/query-scheme-1/8e3fb05f-603a-48f8-b4dd-3820ebd444b2/placeHolder":"","QueryScheme/query-scheme-1/ba4def70-350b-4e83-8d06-2e22a04e1d3e":"下限值比较符","QueryScheme/query-scheme-1/ba4def70-350b-4e83-8d06-2e22a04e1d3e/placeHolder":"","QueryScheme/query-scheme-1/ba4def70-350b-4e83-8d06-2e22a04e1d3e/control/enumValues/0":"＞","QueryScheme/query-scheme-1/ba4def70-350b-4e83-8d06-2e22a04e1d3e/control/enumValues/1":"≥","QueryScheme/query-scheme-1/f0200100-1edb-4441-bef6-ecd7d6741bf8":"圈数上限值","QueryScheme/query-scheme-1/f0200100-1edb-4441-bef6-ecd7d6741bf8/placeHolder":"","QueryScheme/query-scheme-1/dd5ff256-bb64-4828-be80-08fd5f9ee5ce":"上限值比较符","QueryScheme/query-scheme-1/dd5ff256-bb64-4828-be80-08fd5f9ee5ce/placeHolder":"","QueryScheme/query-scheme-1/dd5ff256-bb64-4828-be80-08fd5f9ee5ce/control/enumValues/0":"＜","QueryScheme/query-scheme-1/dd5ff256-bb64-4828-be80-08fd5f9ee5ce/control/enumValues/1":"≤","QueryScheme/query-scheme-1/c35e1405-e80d-4362-ab8f-26556df02aa7":"7跨装焊屏数","QueryScheme/query-scheme-1/c35e1405-e80d-4362-ab8f-26556df02aa7/placeHolder":"","QueryScheme/query-scheme-1/343f81f1-551b-49be-9bcc-5dae17b3f8da":"单屏组装时间","QueryScheme/query-scheme-1/343f81f1-551b-49be-9bcc-5dae17b3f8da/placeHolder":"","QueryScheme/query-scheme-1/1dbcac39-70bd-4cb2-ad1e-0e4f559ffe86":"数据状态","QueryScheme/query-scheme-1/1dbcac39-70bd-4cb2-ad1e-0e4f559ffe86/placeHolder":"","QueryScheme/query-scheme-1/cc84c336-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/cc84c336-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/cc84c336-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/cc84c336-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/cc84c336-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/cc84c336-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/cc84c336-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/cc84c336-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"装配产能列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_5045":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_41825047_e7bh":"线别","GridField/momLineType_41825047_e7bh/enumData/0":"自动线","GridField/momLineType_41825047_e7bh/enumData/1":"手工线","momLimitTurnsRange_f1d72b10_z89q":"圈数范围","momWeldingScreensNumber_c35e1405_n93m":"7跨装焊屏数","momSingleScreenTime_343f81f1_33qu":"单屏组装时间","momCreateEdit_CreatedBy_cc84c336_hgap":"创建人","momCreateEdit_CreatedOn_cc84c336_hrng":"创建时间","momCreateEdit_LastChangedBy_cc84c336_c7sr":"最后修改人","momCreateEdit_LastChangedOn_cc84c336_d651":"最后修改时间"}};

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
          const versionKey = "dgmomglhqyzpcnlist/" + langCode + ".json";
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
