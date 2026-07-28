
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/dgmomglsymhjglwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7/placeHolder":"","TextBox/momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"烘机管理维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momDryingMachineNumber_e2a9d320_qfvq":"烘机编号","TextBox/momDryingMachineNumber_e2a9d320_qfvq/placeHolder":"","momDryingMachineName_ecd0a76e_82r8":"烘机名称","TextBox/momDryingMachineName_ecd0a76e_82r8/placeHolder":"","momDryingMachineType_f3bf5aed_65zo":"烘机类型","EnumField/momDryingMachineType_f3bf5aed_65zo/placeHolder":"","EnumField/momDryingMachineType_f3bf5aed_65zo/enumData/0":"常规","EnumField/momDryingMachineType_f3bf5aed_65zo/enumData/1":"核电","momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7":"仓库名称","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7/placeHolder":"","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7/dialogTitle":"","momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0":"库区名称","LookupEdit/momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0/placeHolder":"","LookupEdit/momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0/dialogTitle":"","momNotes_3ba919ce_g90y":"备注","MultiTextBox/momNotes_3ba919ce_g90y/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsymhjglwh/" + langCode + ".json";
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
