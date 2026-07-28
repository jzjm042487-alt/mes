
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/ljrk/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momDocumentType_8ca169fa_f64a/enumData/1":"报溢入库","root-component":"","root-layout":"","page-main":"","container_9195":"","section_9195":"","Section/section_9195/mainTitle":"主标题","Section/section_9195/subTitle":"","tab_9195":"","tabpage_9195":"零件入库","externalcontainer_3045":"","tab_toolbar_9195":"","tab-page-z807":"零件出库","externalcontainer_1837":"","tab-toolbar-z807":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momCode_538b7729_h7bu":"单据编号","momManufacturers_1cd68707_dmz1":"厂商","momWarehouseId_MomWarehouseId_MomWarehouseName_b0407ec2_8c4n":"仓库名称","momDocumentType_8ca169fa_f64a":"单据类型","GridField/momDocumentType_8ca169fa_f64a/enumData/0":"正常入库","GridField/momDocumentType_8ca169fa_f64a/enumData/2":"正常出库","GridField/momDocumentType_8ca169fa_f64a/enumData/3":"退库","GridField/momDocumentType_8ca169fa_f64a/enumData/4":"报损入库","GridField/momDocumentType_8ca169fa_f64a/enumData/5":"报溢入库","momDocumentTime_03539172_2dr2":"单据时间","momDocumentState_0c3a1afa_z2ik":"单据状态","GridField/momDocumentState_0c3a1afa_z2ik/enumData/0":"已完成","GridField/momDocumentState_0c3a1afa_z2ik/enumData/1":"存草稿","GridField/momDocumentState_0c3a1afa_z2ik/enumData/2":"已红冲","GridField/momDocumentState_0c3a1afa_z2ik/enumData/3":"待出库","GridField/momDocumentState_0c3a1afa_z2ik/enumData/4":"待入库"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ljrk/" + langCode + ".json";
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
