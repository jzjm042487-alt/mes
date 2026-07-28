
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/ybcnjcsjcard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_j6j1/editor/TextBox/momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_fdh6/placeHolder":"","GridField/momOilPressureScreenNo_cafe9d4c_vgi5/editor/TextBox/momOilPressureScreenNo_cafe9d4c_985h/placeHolder":"","GridField/momOilPressureScreenNo_cafe9d4c_vgi5/editor/NumericBox/momOilPressureScreenNo_cafe9d4c_985h/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"油包产能维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","toolBarItem-5lhm":"批量编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_j6j1":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_j6j1/editor/momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_fdh6":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_j6j1/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_fdh6/placeHolder":"","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_j6j1/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_fdh6/dialogTitle":"","momLowerLimitWallThickness_5a707fce_rg04":"壁厚下限值","GridField/momLowerLimitWallThickness_5a707fce_rg04/editor/momLowerLimitWallThickness_5a707fce_7i9w":"壁厚下限值","GridField/momLowerLimitWallThickness_5a707fce_rg04/editor/NumberSpinner/momLowerLimitWallThickness_5a707fce_7i9w/placeHolder":"","momLowerLimitOperator_154e5fcd_ek2o":"壁厚下限值比较符","GridField/momLowerLimitOperator_154e5fcd_ek2o/enumData/0":">","GridField/momLowerLimitOperator_154e5fcd_ek2o/enumData/1":"≥","momUpperLimitWallThickness_afe94537_o2wb":"壁厚上限值","GridField/momUpperLimitWallThickness_afe94537_o2wb/editor/momUpperLimitWallThickness_afe94537_gmyr":"壁厚上限值","GridField/momUpperLimitWallThickness_afe94537_o2wb/editor/NumberSpinner/momUpperLimitWallThickness_afe94537_gmyr/placeHolder":"","momUpperLimitOperator_7d5efde1_cmy3":"壁厚上限值比较符","GridField/momUpperLimitOperator_7d5efde1_cmy3/enumData/0":"<","GridField/momUpperLimitOperator_7d5efde1_cmy3/enumData/1":"≤","momOilPressureScreenNo_cafe9d4c_vgi5":"每日可油包屏数","GridField/momOilPressureScreenNo_cafe9d4c_vgi5/editor/momOilPressureScreenNo_cafe9d4c_985h":"每日可油包屏数","GridField/momOilPressureScreenNo_cafe9d4c_vgi5/editor/NumberSpinner/momOilPressureScreenNo_cafe9d4c_985h/placeHolder":""}};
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
          const versionKey = "ybcnjcsjcard/" + langCode + ".json";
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
