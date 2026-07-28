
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglljpdsym-front/ljpdrwwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"Button-cloned-82j0":"保存","momWarehouseId_54d8099f_srcc":"仓库","LookupEdit/momWarehouseId_54d8099f_srcc/placeHolder":"","LookupEdit/momWarehouseId_54d8099f_srcc/dialogTitle":"","momReservoirArea_05ba8fb3_7n6l":"库区","LookupEdit/momReservoirArea_05ba8fb3_7n6l/placeHolder":"","LookupEdit/momReservoirArea_05ba8fb3_7n6l/dialogTitle":"","momGoodsAllocation_88df0f1c_wi5f":"货位","LookupEdit/momGoodsAllocation_88df0f1c_wi5f/placeHolder":"","LookupEdit/momGoodsAllocation_88df0f1c_wi5f/dialogTitle":"","TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1/placeHolder":"","TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9/placeHolder":"","TextBox/momEmployee_MomEmployee_Name_f010ebf5_k8k8/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件盘点任务维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momCode_f0529325_0urd":"盘点编号","TextBox/momCode_f0529325_0urd/placeHolder":"","momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05":"仓库名称","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05/placeHolder":"","LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05/dialogTitle":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1":"库区名称","LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1/placeHolder":"","LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1/dialogTitle":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9":"货位","LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9/placeHolder":"","LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9/dialogTitle":"","momPartId_d5e643c0_eusa":"零件","LookupEdit/momPartId_d5e643c0_eusa/placeHolder":"","LookupEdit/momPartId_d5e643c0_eusa/dialogTitle":"","momEmployee_MomEmployee_Name_f010ebf5_k8k8":"指定人员","LookupEdit/momEmployee_MomEmployee_Name_f010ebf5_k8k8/placeHolder":"","LookupEdit/momEmployee_MomEmployee_Name_f010ebf5_k8k8/dialogTitle":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglljpdsym-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ljpdrwwh/" + langCode + ".json";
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
