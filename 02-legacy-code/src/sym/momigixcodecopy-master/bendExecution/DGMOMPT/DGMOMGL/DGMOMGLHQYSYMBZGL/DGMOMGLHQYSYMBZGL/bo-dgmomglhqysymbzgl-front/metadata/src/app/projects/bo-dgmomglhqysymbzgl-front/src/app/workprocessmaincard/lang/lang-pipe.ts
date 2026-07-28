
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/workprocessmaincard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"standardProCode_258e55a9_wmts":"标准工序编码","GridField/standardProCode_258e55a9_wmts/editor/standardProCode_258e55a9_g94j":"标准工序编码","GridField/standardProCode_258e55a9_wmts/editor/TextBox/standardProCode_258e55a9_g94j/placeHolder":"","standardProName_6e724192_zrq5":"标准工序名称","GridField/standardProName_6e724192_zrq5/editor/standardProName_6e724192_bq6j":"标准工序名称","GridField/standardProName_6e724192_zrq5/editor/TextBox/standardProName_6e724192_bq6j/placeHolder":"","GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/TextBox/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"车间工序维护卡片","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglcjgxwhs-tab-page":"车间维护子表","dgmomglcjgxwhs-component-ref":"","dgmomglcjgxwhs-tab-toolbar":"","dgmomglcjgxwhsAddButton":"新增","dgmomglcjgxwhsRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","processCode_cde951ed_1jp8":"工序编码","TextBox/processCode_cde951ed_1jp8/placeHolder":"","processName_a0cf206c_ikpx":"工序名称","TextBox/processName_a0cf206c_ikpx/placeHolder":"","workHourMin_c4dea0da_ihz9":"工时公分","TextBox/workHourMin_c4dea0da_ihz9/placeHolder":"","workHourMincoefficient_02f8d6b1_qn3s":"工时公分系数","TextBox/workHourMincoefficient_02f8d6b1_qn3s/placeHolder":"","dgmomglcjgxwhs-component":"","dgmomglcjgxwhs-component-layout":"","dataGrid_dgmomglcjgxwhs":"","DataGrid/dataGrid_dgmomglcjgxwhs/lineNumberTitle":"","DataGrid/dataGrid_dgmomglcjgxwhs/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglcjgxwhs/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglcjgxwhs/OperateColumn":"操作","standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03":"工序名称","GridField/standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03/editor/standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me":"工序名称","GridField/standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03/editor/LookupEdit/standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me/placeHolder":"","GridField/standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03/editor/LookupEdit/standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me/dialogTitle":"","standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci":"工序编码","GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h":"工序编码","GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/LookupEdit/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h/placeHolder":"","GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/LookupEdit/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h/dialogTitle":""}};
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
          const versionKey = "workprocessmaincard/" + langCode + ".json";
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
