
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/gcjmhqyjdglcardform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"header-extend-container":"","header-extend-template":"","main-extend":"","main-extend-template":"","TextBox/momBaseCompany_7fe56802_73l7/placeHolder":"","momCreateEdit_CreatedBy_66752fc5_ih1o":"创建人","TextBox/momCreateEdit_CreatedBy_66752fc5_ih1o/placeHolder":"","momCreateEdit_CreatedOn_66752fc5_4gtp":"创建时间","DateBox/momCreateEdit_CreatedOn_66752fc5_4gtp/placeHolder":"","momCreateEdit_LastChangedBy_66752fc5_94ga":"最后修改人","TextBox/momCreateEdit_LastChangedBy_66752fc5_94ga/placeHolder":"","momCreateEdit_LastChangedOn_66752fc5_56ud":"最后修改时间","DateBox/momCreateEdit_LastChangedOn_66752fc5_56ud/placeHolder":"","momBaseCompany_7fe56802_73l7":"所属公司","LookupEdit/momBaseCompany_7fe56802_73l7/placeHolder":"","LookupEdit/momBaseCompany_7fe56802_73l7/dialogTitle":"","momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_nesz":"公司名称","LookupEdit/momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_nesz/placeHolder":"","LookupEdit/momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_nesz/dialogTitle":"","associatedCompony_AssociatedCompony_MomCompanyName_45cba777_rcjc":"公司名称","LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_rcjc/placeHolder":"","LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_rcjc/dialogTitle":"","momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_h18w":"公司名称","LookupEdit/momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_h18w/placeHolder":"","LookupEdit/momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_h18w/dialogTitle":"","momBaseCompany_7fe56802_ysrj":"所属公司","LookupEdit/momBaseCompany_7fe56802_ysrj/placeHolder":"","LookupEdit/momBaseCompany_7fe56802_ysrj/dialogTitle":"","TextBox/momBaseLeader_4e757cf6_ksll/placeHolder":"","momBaseLeader_4e757cf6_ksll":"基地负责人","LookupEdit/momBaseLeader_4e757cf6_ksll/placeHolder":"","LookupEdit/momBaseLeader_4e757cf6_ksll/dialogTitle":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"基地管理维护表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momBaseCode_50863fc9_jvoi":"基地编码","TextBox/momBaseCode_50863fc9_jvoi/placeHolder":"","momBaseName_292f54d2_pf77":"基地名称","TextBox/momBaseName_292f54d2_pf77/placeHolder":"","momBaseAddress_0bcbbc6f_1izs":"基地地址","TextBox/momBaseAddress_0bcbbc6f_1izs/placeHolder":"","momBaseLeader_MomBaseLeader_Name_545c1091_r32m":"基地负责人","LookupEdit/momBaseLeader_MomBaseLeader_Name_545c1091_r32m/placeHolder":"","LookupEdit/momBaseLeader_MomBaseLeader_Name_545c1091_r32m/dialogTitle":"","associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s":"所属公司","LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s/placeHolder":"","LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s/dialogTitle":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gcjmhqyjdglcardform/" + langCode + ".json";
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
