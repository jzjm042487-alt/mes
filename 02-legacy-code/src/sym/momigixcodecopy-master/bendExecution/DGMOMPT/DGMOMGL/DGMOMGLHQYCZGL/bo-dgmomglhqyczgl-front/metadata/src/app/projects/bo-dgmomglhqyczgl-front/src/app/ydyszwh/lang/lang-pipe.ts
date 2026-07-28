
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyczgl-front/ydyszwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s/placeHolder":"","TextBox/momJobNumber_153ddf27_1ti1/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"材质补偿弹窗","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglsymydyszmx-tab-page":"硬度原始值明细表","dgmomglsymydyszmx-component-ref":"","dgmomglsymydyszmx-tab-toolbar":"","dgmomglsymydyszmxAddButton":"新增","dgmomglsymydyszmxRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s":"材质","LookupEdit/momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s/placeHolder":"","LookupEdit/momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s/dialogTitle":"","momOutsideDiameter_6765a78b_r8z8":"外径","NumberSpinner/momOutsideDiameter_6765a78b_r8z8/placeHolder":"","momWallThickness_c2249503_4ppg":"壁厚","NumberSpinner/momWallThickness_c2249503_4ppg/placeHolder":"","momHardnessBc_c0587ab3_14cr":"补偿值","NumberSpinner/momHardnessBc_c0587ab3_14cr/placeHolder":"","momHardnessBot_f29ea101_0vi4":"硬度值下限","NumberSpinner/momHardnessBot_f29ea101_0vi4/placeHolder":"","momHardnessTop_cbad7499_uxgm":"硬度值上限","NumberSpinner/momHardnessTop_cbad7499_uxgm/placeHolder":"","momJobNumber_153ddf27_1ti1":"工号","LookupEdit/momJobNumber_153ddf27_1ti1/placeHolder":"","LookupEdit/momJobNumber_153ddf27_1ti1/dialogTitle":"","dgmomglsymydyszmx-component":"","dgmomglsymydyszmx-component-layout":"","dataGrid_dgmomglsymydyszmx":"","DataGrid/dataGrid_dgmomglsymydyszmx/lineNumberTitle":"","DataGrid/dataGrid_dgmomglsymydyszmx/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglsymydyszmx/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglsymydyszmx/OperateColumn":"操作","momEquipmentName_ea58a912_8mr0":"设备名称","GridField/momEquipmentName_ea58a912_8mr0/editor/momEquipmentName_ea58a912_vkn8":"设备名称","GridField/momEquipmentName_ea58a912_8mr0/editor/TextBox/momEquipmentName_ea58a912_vkn8/placeHolder":"","momOriginalValue_f8699d4f_h5ij":"原始值","GridField/momOriginalValue_f8699d4f_h5ij/editor/momOriginalValue_f8699d4f_3lwd":"原始值","GridField/momOriginalValue_f8699d4f_h5ij/editor/NumberSpinner/momOriginalValue_f8699d4f_3lwd/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyczgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ydyszwh/" + langCode + ".json";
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
