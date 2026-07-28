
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/rclcnjcsjlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momLowerLimitWallThickness_84221829_ybnm":"壁厚下限值","momUpperLimitWallThickness_a115678c_w2ch":"壁厚上限值","momLowerLimitOperator_85dc461a_sg8o":"壁厚下限值比较符","GridField/momLowerLimitOperator_85dc461a_sg8o/enumData/0":">","GridField/momLowerLimitOperator_85dc461a_sg8o/enumData/1":"≥","momUpperLimitOperator_505bcdf7_9gq5":"壁厚上限值比较符","GridField/momUpperLimitOperator_505bcdf7_9gq5/enumData/0":"<","GridField/momUpperLimitOperator_505bcdf7_9gq5/enumData/1":"≤","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/23333146-4fc9-432c-9708-09c786817cc2":"主键","QueryScheme/query-scheme-1/23333146-4fc9-432c-9708-09c786817cc2/placeHolder":"","QueryScheme/query-scheme-1/70d5f52e-67f1-4ba4-a8ab-993f9cba0d5c":"版本","QueryScheme/query-scheme-1/70d5f52e-67f1-4ba4-a8ab-993f9cba0d5c/placeHolder":"","QueryScheme/query-scheme-1/5ac48a8e-dec3-4190-aa09-a8e6c503b281":"材质","QueryScheme/query-scheme-1/5ac48a8e-dec3-4190-aa09-a8e6c503b281/placeHolder":"","QueryScheme/query-scheme-1/73688517-56a9-4a84-8509-61dc7ba78d00":"主键","QueryScheme/query-scheme-1/73688517-56a9-4a84-8509-61dc7ba78d00/placeHolder":"","QueryScheme/query-scheme-1/440d2620-423c-45bd-96e3-9d237e73ce58":"材质","QueryScheme/query-scheme-1/440d2620-423c-45bd-96e3-9d237e73ce58/placeHolder":"","QueryScheme/query-scheme-1/84221829-157a-47a7-bb4f-e8bd9a012f18":"壁厚范围","QueryScheme/query-scheme-1/84221829-157a-47a7-bb4f-e8bd9a012f18/placeHolder":"","QueryScheme/query-scheme-1/a115678c-0c33-4892-87fd-212e45ac2e28":"壁厚上限值","QueryScheme/query-scheme-1/a115678c-0c33-4892-87fd-212e45ac2e28/placeHolder":"","QueryScheme/query-scheme-1/85dc461a-589c-431f-82a2-f84838d8cdc0":"壁厚下限值比较符","QueryScheme/query-scheme-1/85dc461a-589c-431f-82a2-f84838d8cdc0/placeHolder":"","QueryScheme/query-scheme-1/85dc461a-589c-431f-82a2-f84838d8cdc0/control/enumValues/0":">","QueryScheme/query-scheme-1/85dc461a-589c-431f-82a2-f84838d8cdc0/control/enumValues/1":"≥","QueryScheme/query-scheme-1/505bcdf7-a0dc-41a2-848e-c590427ba3b5":"壁厚上限值比较符","QueryScheme/query-scheme-1/505bcdf7-a0dc-41a2-848e-c590427ba3b5/placeHolder":"","QueryScheme/query-scheme-1/505bcdf7-a0dc-41a2-848e-c590427ba3b5/control/enumValues/0":"<","QueryScheme/query-scheme-1/505bcdf7-a0dc-41a2-848e-c590427ba3b5/control/enumValues/1":"≤","QueryScheme/query-scheme-1/7587224d-e2ea-47a5-ba39-a65e1caf5bf5":"每日可热处理屏数","QueryScheme/query-scheme-1/7587224d-e2ea-47a5-ba39-a65e1caf5bf5/placeHolder":"","QueryScheme/query-scheme-1/6733d76c-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/6733d76c-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/6733d76c-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/6733d76c-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/6733d76c-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/6733d76c-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/6733d76c-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/6733d76c-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/b0f622e0-739c-4181-91da-57b7f3964054":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/b0f622e0-739c-4181-91da-57b7f3964054/placeHolder":"","QueryScheme/query-scheme-1/b0f622e0-739c-4181-91da-57b7f3964054/control/enumValues/true":"true","QueryScheme/query-scheme-1/b0f622e0-739c-4181-91da-57b7f3964054/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"热处理产能列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_3834":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_MomMaterialnew_MomMaterialQuality_440d2620_9ttr":"材质","momWallThicknessRange_8b0e50f2_njss":"壁厚范围","momHotPressureScreenNo_7587224d_itnz":"每日可热处理屏数","momCreateEdit_CreatedBy_6733d76c_7vw4":"创建人","momCreateEdit_CreatedOn_6733d76c_aux6":"创建时间","momCreateEdit_LastChangedBy_6733d76c_ogsi":"最后修改人","momCreateEdit_LastChangedOn_6733d76c_164j":"最后修改时间"}};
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
          const versionKey = "rclcnjcsjlist/" + langCode + ".json";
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
