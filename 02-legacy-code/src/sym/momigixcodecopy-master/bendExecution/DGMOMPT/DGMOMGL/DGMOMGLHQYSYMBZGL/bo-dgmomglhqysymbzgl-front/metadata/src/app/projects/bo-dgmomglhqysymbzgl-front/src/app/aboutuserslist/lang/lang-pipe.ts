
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/aboutuserslist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momEmployeeID_f5e9a7eb_1iar":"用户表id","toolBarItem-jp55":"取消关联","toolBarItem-wxuq":"关联用户","modalcontainer_1961":"","momPostName_4c83c6d4_xqs5":"岗位名称","title":"关联用户列表","momIsTeamLeader_9a08a4d4_x50c":"是否班组长","GridField/momIsTeamLeader_9a08a4d4_x50c/enumData/0":"否","GridField/momIsTeamLeader_9a08a4d4_x50c/enumData/1":"是","momIsForman_bf75cb42_0vz1":"是否作业长","GridField/momIsForman_bf75cb42_0vz1/enumData/0":"否","GridField/momIsForman_bf75cb42_0vz1/enumData/1":"是","momIsTeamLeader_9a08a4d4_dpra":"是否班组长","GridField/momIsTeamLeader_9a08a4d4_dpra/enumData/0":"否","GridField/momIsTeamLeader_9a08a4d4_dpra/enumData/1":"是","momIsForman_bf75cb42_w9ti":"是否作业长","GridField/momIsForman_bf75cb42_w9ti/enumData/0":"否","GridField/momIsForman_bf75cb42_w9ti/enumData/1":"是","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"取消关联","toolBarItem-nt8l":"设置班组长","toolBarItem-t277":"设置作业长","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momEmployeeID_MomEmployeeID_Name_4b068195_ean5":"用户名称","momEmployeeID_MomEmployeeID_Code_5367c6de_q9vs":"用户编号","momIsTeamLeader_1f6a24ae_9yzc":"是否班组长","GridField/momIsTeamLeader_1f6a24ae_9yzc/enumData/0":"否","GridField/momIsTeamLeader_1f6a24ae_9yzc/enumData/1":"是","momIsForman_6699c903_t9gd":"是否作业长","GridField/momIsForman_6699c903_t9gd/enumData/0":"否","GridField/momIsForman_6699c903_t9gd/enumData/1":"是"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "aboutuserslist/" + langCode + ".json";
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
