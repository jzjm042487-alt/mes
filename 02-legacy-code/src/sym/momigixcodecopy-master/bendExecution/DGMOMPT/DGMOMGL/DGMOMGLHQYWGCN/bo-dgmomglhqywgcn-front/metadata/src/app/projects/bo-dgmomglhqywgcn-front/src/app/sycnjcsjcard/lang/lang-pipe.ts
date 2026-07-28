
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/sycnjcsjcard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16/editor/TextBox/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_k93r/placeHolder":"","GridField/momWaterPressureScreenNo_cdbb2ab2_21rd/editor/TextBox/momWaterPressureScreenNo_cdbb2ab2_633y/placeHolder":"","GridField/momWaterPressureScreenNo_cdbb2ab2_21rd/editor/NumericBox/momWaterPressureScreenNo_cdbb2ab2_633y/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"水压产能维护","page-header-toolbar":"","button-add":"新增","button-edit":"单条编辑","toolBarItem-3266":"批量编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16/editor/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_k93r":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_k93r/placeHolder":"","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_k93r/dialogTitle":"","momLowerLimitWallThickness_3f4f0b72_rbfu":"壁厚下限值","GridField/momLowerLimitWallThickness_3f4f0b72_rbfu/editor/momLowerLimitWallThickness_3f4f0b72_yweq":"壁厚下限值","GridField/momLowerLimitWallThickness_3f4f0b72_rbfu/editor/NumberSpinner/momLowerLimitWallThickness_3f4f0b72_yweq/placeHolder":"","momLowerLimitOperator_cd6c41b6_u0k1":"壁厚下限值比较符","GridField/momLowerLimitOperator_cd6c41b6_u0k1/enumData/0":">","GridField/momLowerLimitOperator_cd6c41b6_u0k1/enumData/1":"≥","momUpperLimitWallThickness_07f372aa_giry":"壁厚上限值","GridField/momUpperLimitWallThickness_07f372aa_giry/editor/momUpperLimitWallThickness_07f372aa_c6d1":"壁厚上限值","GridField/momUpperLimitWallThickness_07f372aa_giry/editor/NumberSpinner/momUpperLimitWallThickness_07f372aa_c6d1/placeHolder":"","momUpperLimitOperator_ebbb113e_czmu":"壁厚上限值比较符","GridField/momUpperLimitOperator_ebbb113e_czmu/enumData/0":"<","GridField/momUpperLimitOperator_ebbb113e_czmu/enumData/1":"≤","momWaterPressureScreenNo_cdbb2ab2_21rd":"每日可水压屏数","GridField/momWaterPressureScreenNo_cdbb2ab2_21rd/editor/momWaterPressureScreenNo_cdbb2ab2_633y":"每日可水压屏数","GridField/momWaterPressureScreenNo_cdbb2ab2_21rd/editor/NumberSpinner/momWaterPressureScreenNo_cdbb2ab2_633y/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "sycnjcsjcard/" + langCode + ".json";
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
