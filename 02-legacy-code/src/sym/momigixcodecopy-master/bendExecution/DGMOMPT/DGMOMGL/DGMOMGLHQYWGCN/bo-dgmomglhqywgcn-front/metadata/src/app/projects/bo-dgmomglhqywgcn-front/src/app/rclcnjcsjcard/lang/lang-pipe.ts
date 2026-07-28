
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/rclcnjcsjcard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momHotPressureScreenNo_4305772c_dkn6/editor/TextBox/momHotPressureScreenNo_4305772c_ohei/placeHolder":"","GridField/momHotPressureScreenNo_4305772c_dkn6/editor/NumericBox/momHotPressureScreenNo_4305772c_ohei/placeHolder":"","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_zam6/editor/TextBox/momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_2mfq/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"热处理产能维护","page-header-toolbar":"","button-add":"新增","button-edit":"单条编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-v6qa":"批量编辑","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_zam6":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_zam6/editor/momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_2mfq":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_zam6/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_2mfq/placeHolder":"","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_zam6/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_bd0f4028_2mfq/dialogTitle":"","momLowerLimitWallThickness_5205ba42_6hxf":"壁厚下限值","GridField/momLowerLimitWallThickness_5205ba42_6hxf/editor/momLowerLimitWallThickness_5205ba42_jl1i":"壁厚下限值","GridField/momLowerLimitWallThickness_5205ba42_6hxf/editor/NumberSpinner/momLowerLimitWallThickness_5205ba42_jl1i/placeHolder":"","momLowerLimitOperator_280b3d48_95bd":"壁厚下限值比较符","GridField/momLowerLimitOperator_280b3d48_95bd/enumData/0":">","GridField/momLowerLimitOperator_280b3d48_95bd/enumData/1":"≥","momUpperLimitWallThickness_8f25584d_ra82":"壁厚上限值","GridField/momUpperLimitWallThickness_8f25584d_ra82/editor/momUpperLimitWallThickness_8f25584d_3dzm":"壁厚上限值","GridField/momUpperLimitWallThickness_8f25584d_ra82/editor/NumberSpinner/momUpperLimitWallThickness_8f25584d_3dzm/placeHolder":"","momUpperLimitOperator_08c13221_evdl":"壁厚上限值比较符","GridField/momUpperLimitOperator_08c13221_evdl/enumData/0":"<","GridField/momUpperLimitOperator_08c13221_evdl/enumData/1":"≤","momHotPressureScreenNo_4305772c_dkn6":"每日可热处理屏数","GridField/momHotPressureScreenNo_4305772c_dkn6/editor/momHotPressureScreenNo_4305772c_ohei":"每日可热处理屏数","GridField/momHotPressureScreenNo_4305772c_dkn6/editor/NumberSpinner/momHotPressureScreenNo_4305772c_ohei/placeHolder":""}};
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
          const versionKey = "rclcnjcsjcard/" + langCode + ".json";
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
