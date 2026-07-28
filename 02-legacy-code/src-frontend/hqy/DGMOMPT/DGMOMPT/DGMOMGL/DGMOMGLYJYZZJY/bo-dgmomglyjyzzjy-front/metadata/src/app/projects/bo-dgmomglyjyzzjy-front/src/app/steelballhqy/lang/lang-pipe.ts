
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/steelballhqy/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-container-i31j":"","Section/query-scheme-container-i31j/mainTitle":"","Section/query-scheme-container-i31j/subTitle":"","query-scheme-i31j":"默认筛选方案","QueryScheme/query-scheme-i31j/filterText":"筛选","QueryScheme/query-scheme-i31j/06a7ed11-124c-4625-bb0b-5b98f531c579":"规格","QueryScheme/query-scheme-i31j/06a7ed11-124c-4625-bb0b-5b98f531c579/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"钢球","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","specifications_06a7ed11_hv8z":"规格","GridField/specifications_06a7ed11_hv8z/editor/specifications_06a7ed11_o7ky":"规格","GridField/specifications_06a7ed11_hv8z/editor/TextBox/specifications_06a7ed11_o7ky/placeHolder":"","momCreateEdit_CreatedBy_ced15a3d_9nsg":"创建人","GridField/momCreateEdit_CreatedBy_ced15a3d_9nsg/editor/momCreateEdit_CreatedBy_ced15a3d_9xq9":"创建人","GridField/momCreateEdit_CreatedBy_ced15a3d_9nsg/editor/TextBox/momCreateEdit_CreatedBy_ced15a3d_9xq9/placeHolder":"","momCreateEdit_CreatedOn_ced15a3d_dpfm":"创建时间","GridField/momCreateEdit_CreatedOn_ced15a3d_dpfm/editor/momCreateEdit_CreatedOn_ced15a3d_uuhe":"创建时间","GridField/momCreateEdit_CreatedOn_ced15a3d_dpfm/editor/DateBox/momCreateEdit_CreatedOn_ced15a3d_uuhe/placeHolder":"","momCreateEdit_LastChangedBy_ced15a3d_vugt":"最后修改人","GridField/momCreateEdit_LastChangedBy_ced15a3d_vugt/editor/momCreateEdit_LastChangedBy_ced15a3d_g93c":"最后修改人","GridField/momCreateEdit_LastChangedBy_ced15a3d_vugt/editor/TextBox/momCreateEdit_LastChangedBy_ced15a3d_g93c/placeHolder":"","momCreateEdit_LastChangedOn_ced15a3d_hb8h":"最后修改时间","GridField/momCreateEdit_LastChangedOn_ced15a3d_hb8h/editor/momCreateEdit_LastChangedOn_ced15a3d_g4wd":"最后修改时间","GridField/momCreateEdit_LastChangedOn_ced15a3d_hb8h/editor/DateBox/momCreateEdit_LastChangedOn_ced15a3d_g4wd/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "steelballhqy/" + langCode + ".json";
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
