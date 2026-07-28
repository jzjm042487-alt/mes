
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsympbjhgl-front/dgmomglsympbjhglform/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/9618ac8d-525e-479f-9d82-8f38e915d2fa":"主键","QueryScheme/query-scheme-1/9618ac8d-525e-479f-9d82-8f38e915d2fa/placeHolder":"","QueryScheme/query-scheme-1/04a80c4d-4423-409d-9c2d-e96773b7b734":"版本","QueryScheme/query-scheme-1/04a80c4d-4423-409d-9c2d-e96773b7b734/placeHolder":"","QueryScheme/query-scheme-1/79c70415-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/79c70415-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/79c70415-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/79c70415-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/79c70415-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/79c70415-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/c214f344-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/c214f344-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/fd5220a4-d47e-451e-a37d-49076c1d97e0":"排班名称","QueryScheme/query-scheme-1/fd5220a4-d47e-451e-a37d-49076c1d97e0/placeHolder":"","QueryScheme/query-scheme-1/b3b1cee2-65cf-4cc3-8d84-0a76161c78ce":"所属工厂","QueryScheme/query-scheme-1/b3b1cee2-65cf-4cc3-8d84-0a76161c78ce/placeHolder":"","QueryScheme/query-scheme-1/b3b1cee2-65cf-4cc3-8d84-0a76161c78ce/control/help/dialogTitle":"","QueryScheme/query-scheme-1/9331ca73-b9b5-4495-bb18-c4f9c6ba1a97":"排班班组名称","QueryScheme/query-scheme-1/9331ca73-b9b5-4495-bb18-c4f9c6ba1a97/placeHolder":"","QueryScheme/query-scheme-1/cf5a2154-5672-4a76-9a2f-e70c7abc4ca3":"排班班次","QueryScheme/query-scheme-1/cf5a2154-5672-4a76-9a2f-e70c7abc4ca3/placeHolder":"","QueryScheme/query-scheme-1/3f33fc6c-802b-46a2-aed3-1616bb95c1ff":"备用字段1","QueryScheme/query-scheme-1/3f33fc6c-802b-46a2-aed3-1616bb95c1ff/placeHolder":"","QueryScheme/query-scheme-1/20834df3-9c57-45e2-bbcc-95d5b030d4f6":"备用字段2","QueryScheme/query-scheme-1/20834df3-9c57-45e2-bbcc-95d5b030d4f6/placeHolder":"","QueryScheme/query-scheme-1/4102b786-81a5-466b-af4e-370a9d6b8c70":"备用字段3","QueryScheme/query-scheme-1/4102b786-81a5-466b-af4e-370a9d6b8c70/placeHolder":"","QueryScheme/query-scheme-1/32b558bb-6c3b-4c91-8bc2-4b4e86b7836a":"备用字段4","QueryScheme/query-scheme-1/32b558bb-6c3b-4c91-8bc2-4b4e86b7836a/placeHolder":"","QueryScheme/query-scheme-1/55e13b20-cb2e-4bae-aafe-93f154abab89":"备用字段5","QueryScheme/query-scheme-1/55e13b20-cb2e-4bae-aafe-93f154abab89/placeHolder":"","QueryScheme/query-scheme-1/32dec633-769d-4c8e-8b6f-7df6dfc735a9":"备用字段6","QueryScheme/query-scheme-1/32dec633-769d-4c8e-8b6f-7df6dfc735a9/placeHolder":"","QueryScheme/query-scheme-1/d9671c72-2d2c-4afd-a557-328863420dea":"备用字段7","QueryScheme/query-scheme-1/d9671c72-2d2c-4afd-a557-328863420dea/placeHolder":"","QueryScheme/query-scheme-1/06c01641-68cf-4777-89d9-aa34b8ee0313":"备用字段8","QueryScheme/query-scheme-1/06c01641-68cf-4777-89d9-aa34b8ee0313/placeHolder":"","QueryScheme/query-scheme-1/a6cf023e-42e9-4354-9c2c-fb015c3eaada":"备用字段9","QueryScheme/query-scheme-1/a6cf023e-42e9-4354-9c2c-fb015c3eaada/placeHolder":"","QueryScheme/query-scheme-1/1d19bef3-4e00-4785-9792-6440567c8e53":"备用字段10","QueryScheme/query-scheme-1/1d19bef3-4e00-4785-9792-6440567c8e53/placeHolder":"","QueryScheme/query-scheme-1/749f4221-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/749f4221-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/749f4221-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/749f4221-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/749f4221-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/749f4221-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/749f4221-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/749f4221-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/422ce7e2-6820-4ac6-8dc5-e18741fdb825":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/422ce7e2-6820-4ac6-8dc5-e18741fdb825/placeHolder":"","QueryScheme/query-scheme-1/7397e4a4-ecbf-4c09-ac2a-dae299166850":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/7397e4a4-ecbf-4c09-ac2a-dae299166850/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"排班计划管理","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","button-approve":"提交审批","button-cancel-approve":"取消提交审批","page-main":"","data-grid-component-ref":"","modalcontainer_8636":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momRosterName_fd5220a4_x214":"排班名称","momAffiliatedFactory_b3b1cee2_o1at":"所属工厂","momNameSchedulingTeam_9331ca73_br5b":"排班班组名称","momShiftScheduling_cf5a2154_xsik":"排班班次","momCreateEdit_CreatedBy_749f4221_ktnt":"创建人","momCreateEdit_CreatedOn_749f4221_pvfq":"创建时间","momCreateEdit_LastChangedBy_749f4221_3gbo":"最后修改人","momCreateEdit_LastChangedOn_749f4221_pfsx":"最后修改时间","modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momRosterName_e8180919_wi52/placeHolder":"","modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momRosterName_e8180919_wi52/dialogTitle":"","modalcontainer_8636_dgmomglhqypbjhwh_root-component":"","modalcontainer_8636_dgmomglhqypbjhwh_root-layout":"","modalcontainer_8636_dgmomglhqypbjhwh_page-layout":"","modalcontainer_8636_dgmomglhqypbjhwh_page-container":"","modalcontainer_8636_dgmomglhqypbjhwh_page-header":"","modalcontainer_8636_dgmomglhqypbjhwh_header-nav":"","modalcontainer_8636_dgmomglhqypbjhwh_header-title-container":"","modalcontainer_8636_dgmomglhqypbjhwh_page-header-title":"","modalcontainer_8636_dgmomglhqypbjhwh_title":"排班计划维护","modalcontainer_8636_dgmomglhqypbjhwh_page-header-toolbar":"","modalcontainer_8636_dgmomglhqypbjhwh_button-add":"新增","modalcontainer_8636_dgmomglhqypbjhwh_button-edit":"编辑","modalcontainer_8636_dgmomglhqypbjhwh_basic-form-component-ref":"","modalcontainer_8636_dgmomglhqypbjhwh_footer-buttons":"","modalcontainer_8636_dgmomglhqypbjhwh_button-save":"保存","modalcontainer_8636_dgmomglhqypbjhwh_button-cancel":"取消","modalcontainer_8636_dgmomglhqypbjhwh_basic-form-component":"","modalcontainer_8636_dgmomglhqypbjhwh_basic-form-section":"","modalcontainer_8636_dgmomglhqypbjhwh_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_8636_dgmomglhqypbjhwh_Section/basic-form-section/subTitle":"","modalcontainer_8636_dgmomglhqypbjhwh_basic-form-layout":"","modalcontainer_8636_dgmomglhqypbjhwh_momRosterName_e8180919_wi52":"排班名称","modalcontainer_8636_dgmomglhqypbjhwh_TextBox/momRosterName_e8180919_wi52/placeHolder":"","modalcontainer_8636_dgmomglhqypbjhwh_momAffiliatedFactory_68912123_f5lz":"所属工厂","modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momAffiliatedFactory_68912123_f5lz/placeHolder":"","modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momAffiliatedFactory_68912123_f5lz/dialogTitle":"","modalcontainer_8636_dgmomglhqypbjhwh_momNameSchedulingTeam_afbaa411_rjid":"排班班组名称","modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momNameSchedulingTeam_afbaa411_rjid/placeHolder":"","modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momNameSchedulingTeam_afbaa411_rjid/dialogTitle":"","modalcontainer_8636_dgmomglhqypbjhwh_momShiftScheduling_4356e077_wiy7":"排班班次","modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momShiftScheduling_4356e077_wiy7/placeHolder":"","modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momShiftScheduling_4356e077_wiy7/dialogTitle":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglsympbjhgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsympbjhglform/" + langCode + ".json";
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
