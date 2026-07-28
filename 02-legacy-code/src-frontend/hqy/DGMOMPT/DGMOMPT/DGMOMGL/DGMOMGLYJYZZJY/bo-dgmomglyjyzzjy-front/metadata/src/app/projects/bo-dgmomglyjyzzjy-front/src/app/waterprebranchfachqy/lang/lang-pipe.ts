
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/waterprebranchfachqy/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"分厂水压","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","data-grid-component-ref":"","content-main":"","detail-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","list-filter-container-nbp3":"","list-filter-nbp3":"","ListFilter/list-filter-nbp3/571fec44-448d-4669-b93b-7715b3800df3":"统一编号","ListFilter/list-filter-nbp3/571fec44-448d-4669-b93b-7715b3800df3/placeHolder":"","ListFilter/list-filter-nbp3/affc57f3-6713-4348-8a9b-bbaf6cae91c7":"在用状态","ListFilter/list-filter-nbp3/affc57f3-6713-4348-8a9b-bbaf6cae91c7/placeHolder":"","ListFilter/list-filter-nbp3/affc57f3-6713-4348-8a9b-bbaf6cae91c7/control/enumValues/0":"停用","ListFilter/list-filter-nbp3/affc57f3-6713-4348-8a9b-bbaf6cae91c7/control/enumValues/1":"在用","ListFilter/list-filter-nbp3/b0fa99a3-e2c7-4c3e-98d5-b43f6ff5a1df":"设备名称","ListFilter/list-filter-nbp3/b0fa99a3-e2c7-4c3e-98d5-b43f6ff5a1df/placeHolder":"","ListFilter/list-filter-nbp3/4f776af3-7250-40af-893d-3a70eb1c98cf":"型号","ListFilter/list-filter-nbp3/4f776af3-7250-40af-893d-3a70eb1c98cf/placeHolder":"","ListFilter/list-filter-nbp3/cede082f-efa2-438a-b477-ff614c8179c7":"测量范围","ListFilter/list-filter-nbp3/cede082f-efa2-438a-b477-ff614c8179c7/placeHolder":"","ListFilter/list-filter-nbp3/477f538e-7c46-4a4d-932c-ced000459678":"准确度/分度值","ListFilter/list-filter-nbp3/477f538e-7c46-4a4d-932c-ced000459678/placeHolder":"","ListFilter/list-filter-nbp3/5722ad22-3171-49b7-ade2-d1927b522e0a":"入账时间","ListFilter/list-filter-nbp3/5722ad22-3171-49b7-ade2-d1927b522e0a/placeHolder":"","ListFilter/list-filter-nbp3/b8de182f-0f4e-4c5e-b78d-8ace73905de6":"最近检校时间","ListFilter/list-filter-nbp3/b8de182f-0f4e-4c5e-b78d-8ace73905de6/placeHolder":"","ListFilter/list-filter-nbp3/a05380ab-2948-4d0d-92f7-ff959114cc92":"有效期","ListFilter/list-filter-nbp3/a05380ab-2948-4d0d-92f7-ff959114cc92/placeHolder":"","ListFilter/list-filter-nbp3/403f4fcf-9241-421a-b873-6b7e81e10705":"缓检申请编号","ListFilter/list-filter-nbp3/403f4fcf-9241-421a-b873-6b7e81e10705/placeHolder":"","ListFilter/list-filter-nbp3/c860b078-79ab-4d8e-b5d6-b4a7921d2163":"缓检申请时间","ListFilter/list-filter-nbp3/c860b078-79ab-4d8e-b5d6-b4a7921d2163/placeHolder":"","ListFilter/list-filter-nbp3/clearSelectedText":"清空筛选","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","unifiedNumber_571fec44_svq7":"统一编号","deviceName_b0fa99a3_koek":"设备名称","model_4f776af3_tejx":"型号","measurementRange_cede082f_0281":"测量范围","accuracy_477f538e_p3d6":"准确度/分度值","postingDate_5722ad22_vtf9":"入账时间","lastCalibrationTime_b8de182f_9gb5":"最近检校时间","validUntilTime_a05380ab_vakr":"有效期","slowInspectionNum_403f4fcf_8jy3":"缓检申请编号","slowInspectionTime_c860b078_vujd":"缓检申请时间","enableStatus_affc57f3_d3ny":"在用状态","GridField/enableStatus_affc57f3_d3ny/enumData/0":"停用","GridField/enableStatus_affc57f3_d3ny/enumData/1":"在用","momCreateEdit_CreatedBy_1c7f2730_ht3t":"创建人","momCreateEdit_CreatedOn_1c7f2730_6y1f":"创建时间","momCreateEdit_LastChangedBy_1c7f2730_xksx":"最后修改人","momCreateEdit_LastChangedOn_1c7f2730_o2lg":"最后修改时间","detail-form-component":"","detail-form-section":"","Section/detail-form-section/mainTitle":"基本信息","Section/detail-form-section/subTitle":"","detail-form-layout":"","unifiedNumber_571fec44_jns4":"统一编号","TextBox/unifiedNumber_571fec44_jns4/placeHolder":"","deviceName_b0fa99a3_7ous":"设备名称","TextBox/deviceName_b0fa99a3_7ous/placeHolder":"","model_4f776af3_juyv":"型号","TextBox/model_4f776af3_juyv/placeHolder":"","measurementRange_cede082f_6e09":"测量范围","TextBox/measurementRange_cede082f_6e09/placeHolder":"","accuracy_477f538e_lg0p":"准确度/分度值","TextBox/accuracy_477f538e_lg0p/placeHolder":"","postingDate_5722ad22_ai7d":"入账时间","DateBox/postingDate_5722ad22_ai7d/placeHolder":"","lastCalibrationTime_b8de182f_b5c2":"最近检校时间","DateBox/lastCalibrationTime_b8de182f_b5c2/placeHolder":"","validUntilTime_a05380ab_jr6t":"有效期","DateBox/validUntilTime_a05380ab_jr6t/placeHolder":"","slowInspectionNum_403f4fcf_qiau":"缓检申请编号","TextBox/slowInspectionNum_403f4fcf_qiau/placeHolder":"","slowInspectionTime_c860b078_9wcf":"缓检申请时间","DateBox/slowInspectionTime_c860b078_9wcf/placeHolder":"","enableStatus_affc57f3_9uiu":"在用状态","EnumField/enableStatus_affc57f3_9uiu/placeHolder":"","EnumField/enableStatus_affc57f3_9uiu/enumData/0":"停用","EnumField/enableStatus_affc57f3_9uiu/enumData/1":"在用"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "waterprebranchfachqy/" + langCode + ".json";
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
