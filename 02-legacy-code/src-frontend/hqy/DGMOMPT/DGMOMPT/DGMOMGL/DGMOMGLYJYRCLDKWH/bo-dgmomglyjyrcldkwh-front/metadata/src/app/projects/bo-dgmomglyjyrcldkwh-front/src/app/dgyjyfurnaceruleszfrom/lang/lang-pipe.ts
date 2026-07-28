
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyfurnaceruleszfrom/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","QueryScheme/query-scheme-1/7ebbf7e8-6d04-4631-b9e5-da73f906d464":"热处理典卡号/页数","QueryScheme/query-scheme-1/7ebbf7e8-6d04-4631-b9e5-da73f906d464/placeHolder":"","QueryScheme/query-scheme-1/3caadfea-0b3f-4f30-a17d-b38dab0500ab":"可合炉典卡号/页数","QueryScheme/query-scheme-1/3caadfea-0b3f-4f30-a17d-b38dab0500ab/placeHolder":"","momHeatNumbePage_7ebbf7e8_uro4":"热处理典卡号/页数","momHLHeatNumbePage_3caadfea_r5w1":"可合炉典卡号/页数","momHLHeatNumbePage_MomHLHeatNumbePage_MomNumberPage_71d1ca0e_odn2":"可合炉典卡号","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/7269b7c4-556f-405e-a2d4-c9424e22fd56":"主键","QueryScheme/query-scheme-1/7269b7c4-556f-405e-a2d4-c9424e22fd56/placeHolder":"","QueryScheme/query-scheme-1/e9fa8f46-62c9-453d-b91c-b4789c335ea9":"版本","QueryScheme/query-scheme-1/e9fa8f46-62c9-453d-b91c-b4789c335ea9/placeHolder":"","QueryScheme/query-scheme-1/12ef8a70-e6d0-44c4-af68-cefb9fef8b7e":"备用字段1","QueryScheme/query-scheme-1/12ef8a70-e6d0-44c4-af68-cefb9fef8b7e/placeHolder":"","QueryScheme/query-scheme-1/45c9728f-fe91-4650-861c-41822fb8405b":"备用字段2","QueryScheme/query-scheme-1/45c9728f-fe91-4650-861c-41822fb8405b/placeHolder":"","QueryScheme/query-scheme-1/d1b178ef-8590-4575-916b-ae12b15a07de":"备用字段3","QueryScheme/query-scheme-1/d1b178ef-8590-4575-916b-ae12b15a07de/placeHolder":"","QueryScheme/query-scheme-1/47f7b4dd-07d5-4a6c-883c-e425737f3d34":"备用字段4","QueryScheme/query-scheme-1/47f7b4dd-07d5-4a6c-883c-e425737f3d34/placeHolder":"","QueryScheme/query-scheme-1/dca13074-657d-4c50-b5bd-f79c667786d7":"备用字段5","QueryScheme/query-scheme-1/dca13074-657d-4c50-b5bd-f79c667786d7/placeHolder":"","QueryScheme/query-scheme-1/a2bb346c-2f5d-408f-a221-b65c7cdf212a":"备用字段6","QueryScheme/query-scheme-1/a2bb346c-2f5d-408f-a221-b65c7cdf212a/placeHolder":"","QueryScheme/query-scheme-1/3b97bcf8-a21b-485c-97a5-2d92a5b300c2":"备用字段7","QueryScheme/query-scheme-1/3b97bcf8-a21b-485c-97a5-2d92a5b300c2/placeHolder":"","QueryScheme/query-scheme-1/97de7bc5-d904-43bc-ad8f-f7eae05e100c":"备用字段8","QueryScheme/query-scheme-1/97de7bc5-d904-43bc-ad8f-f7eae05e100c/placeHolder":"","QueryScheme/query-scheme-1/b81228a5-9c09-4077-b4e7-f7b89333a7d1":"备用字段9","QueryScheme/query-scheme-1/b81228a5-9c09-4077-b4e7-f7b89333a7d1/placeHolder":"","QueryScheme/query-scheme-1/d6235578-4ddd-440f-bbc9-3a44f1d9aec6":"备用字段10","QueryScheme/query-scheme-1/d6235578-4ddd-440f-bbc9-3a44f1d9aec6/placeHolder":"","QueryScheme/query-scheme-1/74ea0a7a-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/74ea0a7a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/74ea0a7a-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/74ea0a7a-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/74ea0a7a-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/74ea0a7a-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3/placeHolder":"","QueryScheme/query-scheme-1/f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3/control/enumValues/true":"true","QueryScheme/query-scheme-1/f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3/control/enumValues/false":"false","QueryScheme/query-scheme-1/a6185da0-6192-4aa4-972d-64d68a6f0beb":"热处理典卡号","QueryScheme/query-scheme-1/a6185da0-6192-4aa4-972d-64d68a6f0beb/placeHolder":"","QueryScheme/query-scheme-1/74ea0a7a-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/74ea0a7a-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"合炉规则","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_4329":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momHeatNumbePage_MomHeatNumbePage_MomNumberPage_a6185da0_ocqk":"热处理典卡号","momHLHeatNumbePage_3caadfea_g1iq":"可合炉典卡号/页数","momNode_69ddedf9_ggki":"备注","momCreateEdit_LastChangedBy_74ea0a7a_uu0r":"最后修改人","momCreateEdit_LastChangedOn_74ea0a7a_u6wb":"最后修改时间","modalcontainer_4329_dgyjyfurnacerulestfrom_TextBox/momHeatNumbePage_5906456c_ssie/placeHolder":"","modalcontainer_4329_dgyjyfurnacerulestfrom_momHeatNumbePage_5906456c_ssie":"热处理典卡号/页数","modalcontainer_4329_dgyjyfurnacerulestfrom_LookupEdit/momHeatNumbePage_5906456c_ssie/placeHolder":"","modalcontainer_4329_dgyjyfurnacerulestfrom_LookupEdit/momHeatNumbePage_5906456c_ssie/dialogTitle":"","modalcontainer_4329_dgyjyfurnacerulestfrom_momHLHeatNumbePage_8d665b0c_x6r3":"可合炉典卡号/页数","modalcontainer_4329_dgyjyfurnacerulestfrom_TextBox/momHLHeatNumbePage_8d665b0c_x6r3/placeHolder":"","modalcontainer_4329_dgyjyfurnacerulestfrom_momNode_25ccb2c9_wrnp":"备注","modalcontainer_4329_dgyjyfurnacerulestfrom_MultiTextBox/momNode_25ccb2c9_wrnp/placeHolder":"","modalcontainer_4329_dgyjyfurnacerulestfrom_button-add":"新增","modalcontainer_4329_dgyjyfurnacerulestfrom_button-edit":"编辑","modalcontainer_4329_dgyjyfurnacerulestfrom_momHLHeatNumbePage_MomHLHeatNumbePage_MomNumberPage_ac52d3aa_8c2u":"可合炉典卡号","modalcontainer_4329_dgyjyfurnacerulestfrom_LookupEdit/momHLHeatNumbePage_MomHLHeatNumbePage_MomNumberPage_ac52d3aa_8c2u/placeHolder":"","modalcontainer_4329_dgyjyfurnacerulestfrom_LookupEdit/momHLHeatNumbePage_MomHLHeatNumbePage_MomNumberPage_ac52d3aa_8c2u/dialogTitle":"","modalcontainer_4329_dgyjyfurnacerulestfrom_TextBox/momHLHeatNumbePage_8d665b0c_9w0v/placeHolder":"","modalcontainer_4329_dgyjyfurnacerulestfrom_root-component":"","modalcontainer_4329_dgyjyfurnacerulestfrom_root-layout":"","modalcontainer_4329_dgyjyfurnacerulestfrom_page-header":"","modalcontainer_4329_dgyjyfurnacerulestfrom_header-nav":"","modalcontainer_4329_dgyjyfurnacerulestfrom_header-title-container":"","modalcontainer_4329_dgyjyfurnacerulestfrom_page-header-title":"","modalcontainer_4329_dgyjyfurnacerulestfrom_title":"合炉规则维护","modalcontainer_4329_dgyjyfurnacerulestfrom_page-header-toolbar":"","modalcontainer_4329_dgyjyfurnacerulestfrom_button-save":"保存","modalcontainer_4329_dgyjyfurnacerulestfrom_button-cancel":"取消","modalcontainer_4329_dgyjyfurnacerulestfrom_main-container":"","modalcontainer_4329_dgyjyfurnacerulestfrom_like-card-container":"","modalcontainer_4329_dgyjyfurnacerulestfrom_basic-form-component-ref":"","modalcontainer_4329_dgyjyfurnacerulestfrom_basic-form-component":"","modalcontainer_4329_dgyjyfurnacerulestfrom_basic-form-section":"","modalcontainer_4329_dgyjyfurnacerulestfrom_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_4329_dgyjyfurnacerulestfrom_Section/basic-form-section/subTitle":"","modalcontainer_4329_dgyjyfurnacerulestfrom_basic-form-layout":"","modalcontainer_4329_dgyjyfurnacerulestfrom_momHeatNumbePage_MomHeatNumbePage_MomNumberPage_8ee95f30_ix00":"热处理典卡号","modalcontainer_4329_dgyjyfurnacerulestfrom_LookupEdit/momHeatNumbePage_MomHeatNumbePage_MomNumberPage_8ee95f30_ix00/placeHolder":"","modalcontainer_4329_dgyjyfurnacerulestfrom_LookupEdit/momHeatNumbePage_MomHeatNumbePage_MomNumberPage_8ee95f30_ix00/dialogTitle":"","modalcontainer_4329_dgyjyfurnacerulestfrom_momHLHeatNumbePage_8d665b0c_9w0v":"可合炉典卡号","modalcontainer_4329_dgyjyfurnacerulestfrom_LookupEdit/momHLHeatNumbePage_8d665b0c_9w0v/placeHolder":"","modalcontainer_4329_dgyjyfurnacerulestfrom_LookupEdit/momHLHeatNumbePage_8d665b0c_9w0v/dialogTitle":"","modalcontainer_4329_dgyjyfurnacerulestfrom_momNode_25ccb2c9_0osh":"备注","modalcontainer_4329_dgyjyfurnacerulestfrom_MultiTextBox/momNode_25ccb2c9_0osh/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgyjyfurnaceruleszfrom/" + langCode + ".json";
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
