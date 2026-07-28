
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/sycnjcsjlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momLowerLimitWallThickness_d566f716_my08":"壁厚下限值","momUpperLimitWallThickness_b65a8988_kvgt":"壁厚上限值","momLowerLimitOperator_9b7a8f34_9l0b":"壁厚下限值比较符","GridField/momLowerLimitOperator_9b7a8f34_9l0b/enumData/0":">","GridField/momLowerLimitOperator_9b7a8f34_9l0b/enumData/1":"≥","momUpperLimitOperator_116c6cd2_sqch":"壁厚上限值比较符","GridField/momUpperLimitOperator_116c6cd2_sqch/enumData/0":"<","GridField/momUpperLimitOperator_116c6cd2_sqch/enumData/1":"≤","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/b1b588b1-0e88-4194-8ad0-445568830918":"主键","QueryScheme/query-scheme-1/b1b588b1-0e88-4194-8ad0-445568830918/placeHolder":"","QueryScheme/query-scheme-1/5887ddb3-db51-435e-a8db-220d7ecbd7d3":"版本","QueryScheme/query-scheme-1/5887ddb3-db51-435e-a8db-220d7ecbd7d3/placeHolder":"","QueryScheme/query-scheme-1/b6104432-b8b7-49ab-ab2e-489a75ac8bc7":"材质","QueryScheme/query-scheme-1/b6104432-b8b7-49ab-ab2e-489a75ac8bc7/placeHolder":"","QueryScheme/query-scheme-1/cb05d672-5d33-449a-ba90-36c19db73bc9":"主键","QueryScheme/query-scheme-1/cb05d672-5d33-449a-ba90-36c19db73bc9/placeHolder":"","QueryScheme/query-scheme-1/a4d9ea0e-e6e1-4835-a31f-831e0045c4bd":"材质","QueryScheme/query-scheme-1/a4d9ea0e-e6e1-4835-a31f-831e0045c4bd/placeHolder":"","QueryScheme/query-scheme-1/d566f716-5d6c-4f9b-9b69-a042c548e328":"壁厚范围","QueryScheme/query-scheme-1/d566f716-5d6c-4f9b-9b69-a042c548e328/placeHolder":"","QueryScheme/query-scheme-1/b65a8988-4121-46c1-a738-5036c02c1441":"壁厚上限值","QueryScheme/query-scheme-1/b65a8988-4121-46c1-a738-5036c02c1441/placeHolder":"","QueryScheme/query-scheme-1/9b7a8f34-2557-4ca4-b63c-4684bf23ec58":"壁厚下限值比较符","QueryScheme/query-scheme-1/9b7a8f34-2557-4ca4-b63c-4684bf23ec58/placeHolder":"","QueryScheme/query-scheme-1/9b7a8f34-2557-4ca4-b63c-4684bf23ec58/control/enumValues/0":">","QueryScheme/query-scheme-1/9b7a8f34-2557-4ca4-b63c-4684bf23ec58/control/enumValues/1":"≥","QueryScheme/query-scheme-1/116c6cd2-0240-4388-9f80-77664ecb22e9":"壁厚上限值比较符","QueryScheme/query-scheme-1/116c6cd2-0240-4388-9f80-77664ecb22e9/placeHolder":"","QueryScheme/query-scheme-1/116c6cd2-0240-4388-9f80-77664ecb22e9/control/enumValues/0":"<","QueryScheme/query-scheme-1/116c6cd2-0240-4388-9f80-77664ecb22e9/control/enumValues/1":"≤","QueryScheme/query-scheme-1/195dce91-ea94-4f8b-ba6c-b59df554946f":"每日可水压屏数","QueryScheme/query-scheme-1/195dce91-ea94-4f8b-ba6c-b59df554946f/placeHolder":"","QueryScheme/query-scheme-1/dccc0e00-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/dccc0e00-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/dccc0e00-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/dccc0e00-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/dccc0e00-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/dccc0e00-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/dccc0e00-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/dccc0e00-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/71654e13-55f3-494c-8c5e-11422036b79c":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/71654e13-55f3-494c-8c5e-11422036b79c/placeHolder":"","QueryScheme/query-scheme-1/71654e13-55f3-494c-8c5e-11422036b79c/control/enumValues/true":"true","QueryScheme/query-scheme-1/71654e13-55f3-494c-8c5e-11422036b79c/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"水压产能列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_2951":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_MomMaterialnew_MomMaterialQuality_a4d9ea0e_egxi":"材质","momWallThicknessRange_131307ac_trj5":"壁厚范围","momWaterPressureScreenNo_195dce91_pzgh":"每日可水压屏数","momCreateEdit_CreatedBy_dccc0e00_7ih7":"创建人","momCreateEdit_CreatedOn_dccc0e00_yg97":"创建时间","momCreateEdit_LastChangedBy_dccc0e00_3fwx":"最后修改人","momCreateEdit_LastChangedOn_dccc0e00_p2yl":"最后修改时间"}};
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
          const versionKey = "sycnjcsjlist/" + langCode + ".json";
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
