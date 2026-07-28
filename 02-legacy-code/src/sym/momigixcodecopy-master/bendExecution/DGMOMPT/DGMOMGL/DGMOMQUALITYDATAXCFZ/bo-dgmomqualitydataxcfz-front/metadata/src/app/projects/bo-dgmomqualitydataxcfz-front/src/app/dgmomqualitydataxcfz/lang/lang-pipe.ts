
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomqualitydataxcfz-front/dgmomqualitydataxcfz/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","toolBarItem-7ysg":"启用","toolBarItem-oq8o":"停用","QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/0":"检查项目分组","GridField/momGroupingType_1cf04fc0_l13e/enumData/0":"检查项目分组","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/e69597d5-51ac-4267-8a1f-7620ef8bbe63":"主键","QueryScheme/query-scheme-1/e69597d5-51ac-4267-8a1f-7620ef8bbe63/placeHolder":"","QueryScheme/query-scheme-1/bba0cd8e-060f-4930-aac1-6dfc28b0365e":"版本","QueryScheme/query-scheme-1/bba0cd8e-060f-4930-aac1-6dfc28b0365e/placeHolder":"","QueryScheme/query-scheme-1/690599e0-338c-40c1-8c0b-5fde7a18bb32":"分组名称","QueryScheme/query-scheme-1/690599e0-338c-40c1-8c0b-5fde7a18bb32/placeHolder":"","QueryScheme/query-scheme-1/5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8":"启用停用状态","QueryScheme/query-scheme-1/5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8/placeHolder":"","QueryScheme/query-scheme-1/5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8/control/enumValues/0":"启用","QueryScheme/query-scheme-1/5b57f7ef-5ce0-4b73-8827-6a9d336fc1b8/control/enumValues/1":"停用","QueryScheme/query-scheme-1/031a9403-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/031a9403-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/031a9403-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/031a9403-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/031a9403-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/031a9403-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/031a9403-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/031a9403-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/4b8e83e3-9588-4108-aed4-0b093ffc858e":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/4b8e83e3-9588-4108-aed4-0b093ffc858e/placeHolder":"","QueryScheme/query-scheme-1/4b8e83e3-9588-4108-aed4-0b093ffc858e/control/enumValues/true":"true","QueryScheme/query-scheme-1/4b8e83e3-9588-4108-aed4-0b093ffc858e/control/enumValues/false":"false","QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a":"分组类型","QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/placeHolder":"","QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/1":"检查项目分组","QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/2":"探伤项目分组","QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/3":"生产项目分组","QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/4":"缺陷项目分组","QueryScheme/query-scheme-1/1cf04fc0-1819-4a65-b27f-009109c8148a/control/enumValues/5":"评片项目分组","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"项次分组列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","page-main":"","modalcontainer_2432":"","modalfooter_4121":"","modalcontainer_4980":"","data-grid-component-ref":"","modalfooter_3562":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momState_5b57f7ef_yz0g":"状态","GridField/momState_5b57f7ef_yz0g/enumData/0":"启用","GridField/momState_5b57f7ef_yz0g/enumData/1":"停用","momGroupingType_1cf04fc0_l13e":"分组类型","GridField/momGroupingType_1cf04fc0_l13e/enumData/1":"检查项目分组","GridField/momGroupingType_1cf04fc0_l13e/enumData/2":"探伤项目分组","GridField/momGroupingType_1cf04fc0_l13e/enumData/3":"生产项目分组","GridField/momGroupingType_1cf04fc0_l13e/enumData/4":"缺陷项目分组","GridField/momGroupingType_1cf04fc0_l13e/enumData/5":"评片项目分组","momItemGrouping_690599e0_wnf4":"项次分组","momNotes_bf82604f_yuhi":"备注","momCreateEdit_CreatedBy_031a9403_nd3h":"创建人","momCreateEdit_CreatedOn_031a9403_egmp":"创建时间","momCreateEdit_LastChangedBy_031a9403_nbov":"最后修改人","momCreateEdit_LastChangedOn_031a9403_fbpx":"最后修改时间"}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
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
  transform(key: string, langCode: string, defaultValue?: string) {
    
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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomqualitydataxcfz-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomqualitydataxcfz/" + langCode + ".json";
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
