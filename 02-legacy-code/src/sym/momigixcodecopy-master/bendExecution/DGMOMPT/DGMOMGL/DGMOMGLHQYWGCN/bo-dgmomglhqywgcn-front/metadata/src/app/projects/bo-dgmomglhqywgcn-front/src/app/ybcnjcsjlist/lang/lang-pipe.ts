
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/ybcnjcsjlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momLowerLimitWallThickness_1053c1cd_1e7z":"壁厚下限值","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/5202dfda-6258-44cc-8896-958af505935f":"主键","QueryScheme/query-scheme-1/5202dfda-6258-44cc-8896-958af505935f/placeHolder":"","QueryScheme/query-scheme-1/76b2fc82-d042-4f72-91c8-15e3c289928d":"版本","QueryScheme/query-scheme-1/76b2fc82-d042-4f72-91c8-15e3c289928d/placeHolder":"","QueryScheme/query-scheme-1/bb3fa5a8-61eb-440e-9c66-30c10c744a4d":"材质","QueryScheme/query-scheme-1/bb3fa5a8-61eb-440e-9c66-30c10c744a4d/placeHolder":"","QueryScheme/query-scheme-1/dc19e728-2734-4c82-8eb5-89110f7781f6":"主键","QueryScheme/query-scheme-1/dc19e728-2734-4c82-8eb5-89110f7781f6/placeHolder":"","QueryScheme/query-scheme-1/cd247044-5288-443d-a31e-9590c531409c":"材质","QueryScheme/query-scheme-1/cd247044-5288-443d-a31e-9590c531409c/placeHolder":"","QueryScheme/query-scheme-1/1053c1cd-3efd-4995-b10d-dba04c33d461":"壁厚范围","QueryScheme/query-scheme-1/1053c1cd-3efd-4995-b10d-dba04c33d461/placeHolder":"","QueryScheme/query-scheme-1/cc4d2fe9-5261-413c-9b1c-359904bb96f9":"壁厚上限值","QueryScheme/query-scheme-1/cc4d2fe9-5261-413c-9b1c-359904bb96f9/placeHolder":"","QueryScheme/query-scheme-1/6f60bf75-6367-473a-8740-763f579f9105":"壁厚下限值比较符","QueryScheme/query-scheme-1/6f60bf75-6367-473a-8740-763f579f9105/placeHolder":"","QueryScheme/query-scheme-1/6f60bf75-6367-473a-8740-763f579f9105/control/enumValues/0":">","QueryScheme/query-scheme-1/6f60bf75-6367-473a-8740-763f579f9105/control/enumValues/1":"≥","QueryScheme/query-scheme-1/ae75cb8a-030e-439b-bc21-cbee9971e5a0":"壁厚上限值比较符","QueryScheme/query-scheme-1/ae75cb8a-030e-439b-bc21-cbee9971e5a0/placeHolder":"","QueryScheme/query-scheme-1/ae75cb8a-030e-439b-bc21-cbee9971e5a0/control/enumValues/0":"<","QueryScheme/query-scheme-1/ae75cb8a-030e-439b-bc21-cbee9971e5a0/control/enumValues/1":"≤","QueryScheme/query-scheme-1/69398059-02d0-4a6e-aee1-4d68292b42a0":"每日可油包屏数","QueryScheme/query-scheme-1/69398059-02d0-4a6e-aee1-4d68292b42a0/placeHolder":"","QueryScheme/query-scheme-1/de9c1b61-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/de9c1b61-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/de9c1b61-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/de9c1b61-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/de9c1b61-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/de9c1b61-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/de9c1b61-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/de9c1b61-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/bba8a3a7-c183-441c-b3f9-e6590410d2ef":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/bba8a3a7-c183-441c-b3f9-e6590410d2ef/placeHolder":"","QueryScheme/query-scheme-1/bba8a3a7-c183-441c-b3f9-e6590410d2ef/control/enumValues/true":"true","QueryScheme/query-scheme-1/bba8a3a7-c183-441c-b3f9-e6590410d2ef/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"油包产能列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_2108":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_MomMaterialnew_MomMaterialQuality_cd247044_wcck":"材质","momWallThicknessRange_2a008ddb_p5ml":"壁厚范围","momOilPressureScreenNo_69398059_eyxi":"每日可油包屏数","momCreateEdit_CreatedBy_de9c1b61_539v":"创建人","momCreateEdit_CreatedOn_de9c1b61_ke4v":"创建时间","momCreateEdit_LastChangedBy_de9c1b61_or4m":"最后修改人","momCreateEdit_LastChangedOn_de9c1b61_bh5j":"最后修改时间"}};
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
          const versionKey = "ybcnjcsjlist/" + langCode + ".json";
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
