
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/dgmomglsymbzglwhform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momAffWorkCenter_e960214e_0ix6/placeHolder":"","momAffFactory_3a530861_ohs1":"所属工厂","LookupEdit/momAffFactory_3a530861_ohs1/placeHolder":"","LookupEdit/momAffFactory_3a530861_ohs1/dialogTitle":"","momAffFactory_MomAffFactory_MomFactoryName_df719fa7_5mi3":"所属工厂","LookupEdit/momAffFactory_MomAffFactory_MomFactoryName_df719fa7_5mi3/placeHolder":"","LookupEdit/momAffFactory_MomAffFactory_MomFactoryName_df719fa7_5mi3/dialogTitle":"","momAffFactory_3a530861_o8r1":"所属工厂","LookupEdit/momAffFactory_3a530861_o8r1/placeHolder":"","LookupEdit/momAffFactory_3a530861_o8r1/dialogTitle":"","momAffWorkCenter_e960214e_0ix6":"所属工作中心","LookupEdit/momAffWorkCenter_e960214e_0ix6/placeHolder":"","LookupEdit/momAffWorkCenter_e960214e_0ix6/dialogTitle":"","TextBox/momProductionLine_MomProductionLine_MomLineName_f9cbe135_yxgj/placeHolder":"","momProductionLine_MomProductionLine_MomLineName_f9cbe135_yxgj":"产线名称","LookupEdit/momProductionLine_MomProductionLine_MomLineName_f9cbe135_yxgj/placeHolder":"","LookupEdit/momProductionLine_MomProductionLine_MomLineName_f9cbe135_yxgj/dialogTitle":"","TextBox/momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"班组管理维护表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momTeamCode_85d0ccf4_aqf2":"班组编码","TextBox/momTeamCode_85d0ccf4_aqf2/placeHolder":"","momTeamName_480aa200_a2jj":"班组名称","TextBox/momTeamName_480aa200_a2jj/placeHolder":"","momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr":"工厂名称","LookupEdit/momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr/placeHolder":"","LookupEdit/momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr/dialogTitle":"","momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu":"工作中心名称","LookupEdit/momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu/placeHolder":"","LookupEdit/momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu/dialogTitle":"","momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv":"产线名称","LookupEdit/momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv/placeHolder":"","LookupEdit/momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv/dialogTitle":"","workshopCode_fd62e8f9_1ulq":"车间编码","EnumField/workshopCode_fd62e8f9_1ulq/placeHolder":"","EnumField/workshopCode_fd62e8f9_1ulq/enumData/0":"A102","EnumField/workshopCode_fd62e8f9_1ulq/enumData/1":"A102_2"}};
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
          const versionKey = "dgmomglsymbzglwhform/" + langCode + ".json";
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
