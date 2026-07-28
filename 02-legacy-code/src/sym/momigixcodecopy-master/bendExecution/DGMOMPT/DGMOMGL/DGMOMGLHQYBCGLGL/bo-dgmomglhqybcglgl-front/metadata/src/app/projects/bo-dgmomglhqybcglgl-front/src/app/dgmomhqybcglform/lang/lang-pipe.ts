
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybcglgl-front/dgmomhqybcglform/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查询","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/0ed430d1-4f6e-4c91-9998-39a11405da45":"主键","QueryScheme/query-scheme-1/0ed430d1-4f6e-4c91-9998-39a11405da45/placeHolder":"","QueryScheme/query-scheme-1/69f290fc-14e7-404b-be39-4cc9acd84482":"版本","QueryScheme/query-scheme-1/69f290fc-14e7-404b-be39-4cc9acd84482/placeHolder":"","QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/1e793920-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/1e793920-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/7d5d9126-c4f1-47a6-b49d-a5006470af19":"班次编码","QueryScheme/query-scheme-1/7d5d9126-c4f1-47a6-b49d-a5006470af19/placeHolder":"","QueryScheme/query-scheme-1/01b87da2-4022-4e99-bdbb-a2581eb024bb":"班次名称","QueryScheme/query-scheme-1/01b87da2-4022-4e99-bdbb-a2581eb024bb/placeHolder":"","QueryScheme/query-scheme-1/9aad5f95-7ee7-4806-8705-07bc8a92d2b3":"考勤开始时间","QueryScheme/query-scheme-1/9aad5f95-7ee7-4806-8705-07bc8a92d2b3/placeHolder":"","QueryScheme/query-scheme-1/b6f72f0c-85c4-4635-9a63-b3dab735f8c0":"考勤接收时间","QueryScheme/query-scheme-1/b6f72f0c-85c4-4635-9a63-b3dab735f8c0/placeHolder":"","QueryScheme/query-scheme-1/c8cf3f97-6e87-4369-a793-66e3820df384":"所属公司","QueryScheme/query-scheme-1/c8cf3f97-6e87-4369-a793-66e3820df384/placeHolder":"","QueryScheme/query-scheme-1/cf869b4f-bd38-45f8-8f64-c0d2c20760c6":"备用字段1","QueryScheme/query-scheme-1/cf869b4f-bd38-45f8-8f64-c0d2c20760c6/placeHolder":"","QueryScheme/query-scheme-1/8bbbba7c-084a-4840-88c4-eaf019876794":"备用字段2","QueryScheme/query-scheme-1/8bbbba7c-084a-4840-88c4-eaf019876794/placeHolder":"","QueryScheme/query-scheme-1/9abe0e74-687b-4ca1-8948-863ed2987e01":"备用字段3","QueryScheme/query-scheme-1/9abe0e74-687b-4ca1-8948-863ed2987e01/placeHolder":"","QueryScheme/query-scheme-1/044106e8-3ab2-4b67-83eb-5f2415fcc397":"备用字段4","QueryScheme/query-scheme-1/044106e8-3ab2-4b67-83eb-5f2415fcc397/placeHolder":"","QueryScheme/query-scheme-1/1b993f02-cf41-4f59-ab41-1774b4a415d4":"备用字段5","QueryScheme/query-scheme-1/1b993f02-cf41-4f59-ab41-1774b4a415d4/placeHolder":"","QueryScheme/query-scheme-1/739b2b2e-6dd0-49e2-985b-057a1be39e1c":"备用字段6","QueryScheme/query-scheme-1/739b2b2e-6dd0-49e2-985b-057a1be39e1c/placeHolder":"","QueryScheme/query-scheme-1/ef0bf367-6531-439b-bfa6-03f4c7c73dda":"备用字段7","QueryScheme/query-scheme-1/ef0bf367-6531-439b-bfa6-03f4c7c73dda/placeHolder":"","QueryScheme/query-scheme-1/f0fdf091-8942-41e9-abe8-a4d2cbe7af78":"备用字段8","QueryScheme/query-scheme-1/f0fdf091-8942-41e9-abe8-a4d2cbe7af78/placeHolder":"","QueryScheme/query-scheme-1/5c73bb9b-c4f8-4875-968e-1e863fe8890a":"备用字段9","QueryScheme/query-scheme-1/5c73bb9b-c4f8-4875-968e-1e863fe8890a/placeHolder":"","QueryScheme/query-scheme-1/1e36f322-e809-4fc6-877c-fdf60a68a929":"备用字段10","QueryScheme/query-scheme-1/1e36f322-e809-4fc6-877c-fdf60a68a929/placeHolder":"","QueryScheme/query-scheme-1/20f4eca0-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/20f4eca0-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/20f4eca0-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/20f4eca0-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/20f4eca0-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/20f4eca0-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/20f4eca0-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/20f4eca0-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/6e7cbbcd-c968-491c-be86-e8a803657155":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/6e7cbbcd-c968-491c-be86-e8a803657155/placeHolder":"","QueryScheme/query-scheme-1/13437549-5df2-41b0-8fb8-61f77918f034":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/13437549-5df2-41b0-8fb8-61f77918f034/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"班次管理表单","page-header-toolbar":"","button-add":"新增","button-edit":"修改","button-delete":"删除","page-main":"","modalcontainer_1009":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momClassesCode_7d5d9126_yck0":"班次编码","momClassesName_01b87da2_vnm4":"班次名称","momAttendanceStart_9aad5f95_9fs0":"考勤开始时间","momAttendanceEnd_b6f72f0c_86pi":"考勤结束时间","momAffiliatedCompany_c8cf3f97_tl5y":"所属公司","momCreateEdit_CreatedBy_20f4eca0_qkie":"创建人","momCreateEdit_CreatedOn_20f4eca0_acoi":"创建时间","momCreateEdit_LastChangedBy_20f4eca0_rs2s":"最后修改人","momCreateEdit_LastChangedOn_20f4eca0_fi3r":"最后修改时间","modalcontainer_1009_dgmomhqybcglwhform_root-component":"","modalcontainer_1009_dgmomhqybcglwhform_root-layout":"","modalcontainer_1009_dgmomhqybcglwhform_page-layout":"","modalcontainer_1009_dgmomhqybcglwhform_page-container":"","modalcontainer_1009_dgmomhqybcglwhform_page-header":"","modalcontainer_1009_dgmomhqybcglwhform_header-nav":"","modalcontainer_1009_dgmomhqybcglwhform_header-title-container":"","modalcontainer_1009_dgmomhqybcglwhform_page-header-title":"","modalcontainer_1009_dgmomhqybcglwhform_title":"班次管理维护表单","modalcontainer_1009_dgmomhqybcglwhform_page-header-toolbar":"","modalcontainer_1009_dgmomhqybcglwhform_button-add":"新增","modalcontainer_1009_dgmomhqybcglwhform_button-edit":"编辑","modalcontainer_1009_dgmomhqybcglwhform_basic-form-component-ref":"","modalcontainer_1009_dgmomhqybcglwhform_footer-buttons":"","modalcontainer_1009_dgmomhqybcglwhform_button-save":"保存","modalcontainer_1009_dgmomhqybcglwhform_button-cancel":"取消","modalcontainer_1009_dgmomhqybcglwhform_basic-form-component":"","modalcontainer_1009_dgmomhqybcglwhform_basic-form-section":"","modalcontainer_1009_dgmomhqybcglwhform_Section/basic-form-section/mainTitle":"班次维护","modalcontainer_1009_dgmomhqybcglwhform_Section/basic-form-section/subTitle":"","modalcontainer_1009_dgmomhqybcglwhform_basic-form-layout":"","modalcontainer_1009_dgmomhqybcglwhform_momClassesCode_9731db5d_gjbe":"班次编码","modalcontainer_1009_dgmomhqybcglwhform_TextBox/momClassesCode_9731db5d_gjbe/placeHolder":"","modalcontainer_1009_dgmomhqybcglwhform_momClassesName_0d02c214_kbdx":"班次名称","modalcontainer_1009_dgmomhqybcglwhform_TextBox/momClassesName_0d02c214_kbdx/placeHolder":"","modalcontainer_1009_dgmomhqybcglwhform_momAttendanceStart_96e38ef9_4n8d":"考勤开始时间","modalcontainer_1009_dgmomhqybcglwhform_DateBox/momAttendanceStart_96e38ef9_4n8d/placeHolder":"","modalcontainer_1009_dgmomhqybcglwhform_momAttendanceEnd_bd162fd4_ie9o":"考勤结束时间","modalcontainer_1009_dgmomhqybcglwhform_DateBox/momAttendanceEnd_bd162fd4_ie9o/placeHolder":"","modalcontainer_1009_dgmomhqybcglwhform_momAffiliatedCompany_00342c15_z9zm":"所属公司","modalcontainer_1009_dgmomhqybcglwhform_LookupEdit/momAffiliatedCompany_00342c15_z9zm/placeHolder":"","modalcontainer_1009_dgmomhqybcglwhform_LookupEdit/momAffiliatedCompany_00342c15_z9zm/dialogTitle":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybcglgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomhqybcglform/" + langCode + ".json";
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
