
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgzyz-front/yjygsdgxcard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/workshop_Workshop_MomFactoryName_86ba7621_wew0/placeHolder":"","GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/TextBox/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip/placeHolder":"","GridField/standardProcess_StandardProcess_MomProcessName_8f353871_rd26/editor/TextBox/standardProcess_StandardProcess_MomProcessName_8f353871_3zrv/placeHolder":"","standardProcess_StandardProcess_MomProcessName_8f353871_rd26":"标准工序","GridField/standardProcess_StandardProcess_MomProcessName_8f353871_rd26/editor/standardProcess_StandardProcess_MomProcessName_8f353871_3zrv":"标准工序","GridField/standardProcess_StandardProcess_MomProcessName_8f353871_rd26/editor/LookupEdit/standardProcess_StandardProcess_MomProcessName_8f353871_3zrv/placeHolder":"","GridField/standardProcess_StandardProcess_MomProcessName_8f353871_rd26/editor/LookupEdit/standardProcess_StandardProcess_MomProcessName_8f353871_3zrv/dialogTitle":"","standardProcess_StandardProcess_MomProcessName_8a4509e4_omgv":"标准工序","GridField/standardProcess_StandardProcess_MomProcessName_8a4509e4_omgv/editor/standardProcess_StandardProcess_MomProcessName_8a4509e4_24a3":"标准工序","GridField/standardProcess_StandardProcess_MomProcessName_8a4509e4_omgv/editor/LookupEdit/standardProcess_StandardProcess_MomProcessName_8a4509e4_24a3/placeHolder":"","GridField/standardProcess_StandardProcess_MomProcessName_8a4509e4_omgv/editor/LookupEdit/standardProcess_StandardProcess_MomProcessName_8a4509e4_24a3/dialogTitle":"","GridField/standardProcess_8f79b548_79q8/editor/TextBox/standardProcess_8f79b548_xg47/placeHolder":"","standardProcess_8f79b548_79q8":"标准工序id","GridField/standardProcess_8f79b548_79q8/editor/standardProcess_8f79b548_xg47":"标准工序id","GridField/standardProcess_8f79b548_79q8/editor/LookupEdit/standardProcess_8f79b548_xg47/placeHolder":"","GridField/standardProcess_8f79b548_79q8/editor/LookupEdit/standardProcess_8f79b548_xg47/dialogTitle":"","standardProcess_8f79b548_4pm2":"标准工序id","GridField/standardProcess_8f79b548_4pm2/editor/standardProcess_8f79b548_bdye":"标准工序id","GridField/standardProcess_8f79b548_4pm2/editor/TextBox/standardProcess_8f79b548_bdye/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工时大工序主子表维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","prosassociationmx-tab-page":"大工序明细工序关联表","prosassociationmx-component-ref":"","prosassociationmx-tab-toolbar":"","prosassociationmxAddButton":"新增","prosassociationmxRemoveButton":"删除","progrouppermx-tab-page":"大工序班组分配比例表","progrouppermx-component-ref":"","progrouppermx-tab-toolbar":"","progrouppermxAddButton":"新增","progrouppermxRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","processesName_2e85594f_kau7":"大工序名称","TextBox/processesName_2e85594f_kau7/placeHolder":"","workshop_Workshop_MomFactoryName_86ba7621_wew0":"车间","LookupEdit/workshop_Workshop_MomFactoryName_86ba7621_wew0/placeHolder":"","LookupEdit/workshop_Workshop_MomFactoryName_86ba7621_wew0/dialogTitle":"","momIsProBalance_5a81e906_scac":"是否工序平衡","EnumField/momIsProBalance_5a81e906_scac/placeHolder":"","EnumField/momIsProBalance_5a81e906_scac/enumData/0":"否","EnumField/momIsProBalance_5a81e906_scac/enumData/1":"是","prosassociationmx-component":"","prosassociationmx-component-layout":"","dataGrid_prosassociationmx":"","DataGrid/dataGrid_prosassociationmx/lineNumberTitle":"","DataGrid/dataGrid_prosassociationmx/OperateEditButton":"编辑","DataGrid/dataGrid_prosassociationmx/OperateDeleteButton":"删除","DataGrid/dataGrid_prosassociationmx/OperateColumn":"操作","standardProcessName_2e18a58c_ffrl":"标准工序名称","GridField/standardProcessName_2e18a58c_ffrl/editor/standardProcessName_2e18a58c_1b3j":"标准工序名称","GridField/standardProcessName_2e18a58c_ffrl/editor/LookupEdit/standardProcessName_2e18a58c_1b3j/placeHolder":"","GridField/standardProcessName_2e18a58c_ffrl/editor/LookupEdit/standardProcessName_2e18a58c_1b3j/dialogTitle":"","standardProcessCode_89488133_1x76":"标准工序编码","GridField/standardProcessCode_89488133_1x76/editor/standardProcessCode_89488133_wmx4":"标准工序编码","GridField/standardProcessCode_89488133_1x76/editor/TextBox/standardProcessCode_89488133_wmx4/placeHolder":"","distributionRatio_c539a896_c642":"分配比例","GridField/distributionRatio_c539a896_c642/editor/distributionRatio_c539a896_0fmg":"分配比例","GridField/distributionRatio_c539a896_c642/editor/NumberSpinner/distributionRatio_c539a896_0fmg/placeHolder":"","progrouppermx-component":"","progrouppermx-component-layout":"","dataGrid_progrouppermx":"","DataGrid/dataGrid_progrouppermx/lineNumberTitle":"","DataGrid/dataGrid_progrouppermx/OperateEditButton":"编辑","DataGrid/dataGrid_progrouppermx/OperateDeleteButton":"删除","DataGrid/dataGrid_progrouppermx/OperateColumn":"操作","teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh":"班组名称","GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip":"班组名称","GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/LookupEdit/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip/placeHolder":"","GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/LookupEdit/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip/dialogTitle":"","distributionRatio_ce0c1fd1_ulni":"分配比例","GridField/distributionRatio_ce0c1fd1_ulni/editor/distributionRatio_ce0c1fd1_irup":"分配比例","GridField/distributionRatio_ce0c1fd1_ulni/editor/NumberSpinner/distributionRatio_ce0c1fd1_irup/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgzyz-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "yjygsdgxcard/" + langCode + ".json";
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
