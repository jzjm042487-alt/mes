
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/performanceallocation/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/d1dec88f-8880-4aef-b0d4-be2f67dc95e6":"主键","QueryScheme/query-scheme-1/d1dec88f-8880-4aef-b0d4-be2f67dc95e6/placeHolder":"","QueryScheme/query-scheme-1/80ed5213-4b68-4eca-8b37-2e206798a5cc":"版本","QueryScheme/query-scheme-1/80ed5213-4b68-4eca-8b37-2e206798a5cc/placeHolder":"","QueryScheme/query-scheme-1/fa5a8fb4-b44c-4a11-b436-6816d84b7f52":"外径","QueryScheme/query-scheme-1/fa5a8fb4-b44c-4a11-b436-6816d84b7f52/placeHolder":"","QueryScheme/query-scheme-1/030df97c-5dbd-4a74-b0cf-44a52843d3b0":"壁厚","QueryScheme/query-scheme-1/030df97c-5dbd-4a74-b0cf-44a52843d3b0/placeHolder":"","QueryScheme/query-scheme-1/7482e385-2804-4a46-ba4c-45823309d458":"规格","QueryScheme/query-scheme-1/7482e385-2804-4a46-ba4c-45823309d458/placeHolder":"","QueryScheme/query-scheme-1/a7b38d6c-3919-48fc-ad7d-5327943f1b10":"工序关联","QueryScheme/query-scheme-1/a7b38d6c-3919-48fc-ad7d-5327943f1b10/placeHolder":"","QueryScheme/query-scheme-1/4878a965-0a73-44c6-90d4-cae2f30650af":"主键","QueryScheme/query-scheme-1/4878a965-0a73-44c6-90d4-cae2f30650af/placeHolder":"","QueryScheme/query-scheme-1/3873f982-1d3a-41ff-bf2a-7767099c6962":"工序名称","QueryScheme/query-scheme-1/3873f982-1d3a-41ff-bf2a-7767099c6962/placeHolder":"","QueryScheme/query-scheme-1/b4d4ed0b-94b6-403a-807d-0f85e627a336":"标准工序","QueryScheme/query-scheme-1/b4d4ed0b-94b6-403a-807d-0f85e627a336/placeHolder":"","QueryScheme/query-scheme-1/381bfdf4-a1c8-4fed-b505-584d0dde8024":"主键","QueryScheme/query-scheme-1/381bfdf4-a1c8-4fed-b505-584d0dde8024/placeHolder":"","QueryScheme/query-scheme-1/8c79f897-8f10-4808-901a-7d39ac9b8629":"工序名称","QueryScheme/query-scheme-1/8c79f897-8f10-4808-901a-7d39ac9b8629/placeHolder":"","QueryScheme/query-scheme-1/6fa49272-76d9-49c2-9944-e949ab06bfa8":"系数1","QueryScheme/query-scheme-1/6fa49272-76d9-49c2-9944-e949ab06bfa8/placeHolder":"","QueryScheme/query-scheme-1/71e7954f-1ece-42c6-bdca-2a5d2049b5b9":"系数2","QueryScheme/query-scheme-1/71e7954f-1ece-42c6-bdca-2a5d2049b5b9/placeHolder":"","QueryScheme/query-scheme-1/19bb375e-d3b1-4d1e-9856-572f44db0779":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/19bb375e-d3b1-4d1e-9856-572f44db0779/placeHolder":"","QueryScheme/query-scheme-1/19bb375e-d3b1-4d1e-9856-572f44db0779/control/enumValues/true":"true","QueryScheme/query-scheme-1/19bb375e-d3b1-4d1e-9856-572f44db0779/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"绩效配置管理","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_2586":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","externalDiameter_fa5a8fb4_7klp":"外径","wallThickness_030df97c_8cwt":"壁厚","specifications_7482e385_cmjd":"规格","processCorrelation_ProcessCorrelation_MomProcessName_3873f982_ddfp":"大工序(工序关联)","standardProcess_StandardProcess_MomProcessName_8c79f897_18os":"标准工序","coefficient1_6fa49272_cal7":"系数1","coefficient2_71e7954f_xm7h":"系数2","momLength_1bf828ec_v6jj":"长度","momWidth_cfe35711_31et":"宽度","momHeight_fd507a19_z0fe":"高度","modalcontainer_2586_performanceallocationwh_TextBox/processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq/placeHolder":"","modalcontainer_2586_performanceallocationwh_TextBox/standardProcess_StandardProcess_MomProcessName_e989367b_wl5y/placeHolder":"","modalcontainer_2586_performanceallocationwh_root-component":"","modalcontainer_2586_performanceallocationwh_root-layout":"","modalcontainer_2586_performanceallocationwh_page-layout":"","modalcontainer_2586_performanceallocationwh_page-container":"","modalcontainer_2586_performanceallocationwh_page-header":"","modalcontainer_2586_performanceallocationwh_header-nav":"","modalcontainer_2586_performanceallocationwh_header-title-container":"","modalcontainer_2586_performanceallocationwh_page-header-title":"","modalcontainer_2586_performanceallocationwh_title":"绩效配置维护页面","modalcontainer_2586_performanceallocationwh_page-header-toolbar":"","modalcontainer_2586_performanceallocationwh_button-add":"新增","modalcontainer_2586_performanceallocationwh_button-edit":"编辑","modalcontainer_2586_performanceallocationwh_basic-form-component-ref":"","modalcontainer_2586_performanceallocationwh_footer-buttons":"","modalcontainer_2586_performanceallocationwh_button-save":"保存","modalcontainer_2586_performanceallocationwh_button-cancel":"取消","modalcontainer_2586_performanceallocationwh_basic-form-component":"","modalcontainer_2586_performanceallocationwh_basic-form-section":"","modalcontainer_2586_performanceallocationwh_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_2586_performanceallocationwh_Section/basic-form-section/subTitle":"","modalcontainer_2586_performanceallocationwh_basic-form-layout":"","modalcontainer_2586_performanceallocationwh_externalDiameter_d394ccf8_rzqa":"外径","modalcontainer_2586_performanceallocationwh_TextBox/externalDiameter_d394ccf8_rzqa/placeHolder":"","modalcontainer_2586_performanceallocationwh_wallThickness_758ee45a_f1za":"壁厚","modalcontainer_2586_performanceallocationwh_TextBox/wallThickness_758ee45a_f1za/placeHolder":"","modalcontainer_2586_performanceallocationwh_processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq":"工序关联","modalcontainer_2586_performanceallocationwh_LookupEdit/processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq/placeHolder":"","modalcontainer_2586_performanceallocationwh_LookupEdit/processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq/dialogTitle":"","modalcontainer_2586_performanceallocationwh_standardProcess_StandardProcess_MomProcessName_e989367b_wl5y":"标准工序","modalcontainer_2586_performanceallocationwh_LookupEdit/standardProcess_StandardProcess_MomProcessName_e989367b_wl5y/placeHolder":"","modalcontainer_2586_performanceallocationwh_LookupEdit/standardProcess_StandardProcess_MomProcessName_e989367b_wl5y/dialogTitle":"","modalcontainer_2586_performanceallocationwh_coefficient1_ef0d9229_vy49":"系数1","modalcontainer_2586_performanceallocationwh_TextBox/coefficient1_ef0d9229_vy49/placeHolder":"","modalcontainer_2586_performanceallocationwh_coefficient2_93fd5226_2z2t":"系数2","modalcontainer_2586_performanceallocationwh_TextBox/coefficient2_93fd5226_2z2t/placeHolder":"","modalcontainer_2586_performanceallocationwh_momLength_af65a7a9_b75m":"长度","modalcontainer_2586_performanceallocationwh_TextBox/momLength_af65a7a9_b75m/placeHolder":"","modalcontainer_2586_performanceallocationwh_momWidth_42722542_4jm9":"宽度","modalcontainer_2586_performanceallocationwh_TextBox/momWidth_42722542_4jm9/placeHolder":"","modalcontainer_2586_performanceallocationwh_momHeight_d98c2813_pcym":"高度","modalcontainer_2586_performanceallocationwh_TextBox/momHeight_d98c2813_pcym/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "performanceallocation/" + langCode + ".json";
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
