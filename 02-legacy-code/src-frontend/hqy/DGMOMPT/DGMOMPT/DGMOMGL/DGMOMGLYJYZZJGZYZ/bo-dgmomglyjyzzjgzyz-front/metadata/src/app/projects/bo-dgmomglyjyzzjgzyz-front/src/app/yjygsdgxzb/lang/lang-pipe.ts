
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgzyz-front/yjygsdgxzb/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/b855b8eb-2a2c-47df-89b5-381f6d805295":"主键","QueryScheme/query-scheme-1/b855b8eb-2a2c-47df-89b5-381f6d805295/placeHolder":"","QueryScheme/query-scheme-1/3fd4948b-f9bf-4307-9c9f-de28f9564ef5":"版本","QueryScheme/query-scheme-1/3fd4948b-f9bf-4307-9c9f-de28f9564ef5/placeHolder":"","QueryScheme/query-scheme-1/67897410-2ff2-4e7d-bd25-92c8dd8d0b1d":"大工序名称","QueryScheme/query-scheme-1/67897410-2ff2-4e7d-bd25-92c8dd8d0b1d/placeHolder":"","QueryScheme/query-scheme-1/546b712a-930c-4b5e-9e0d-b10ea8034d98":"车间ID","QueryScheme/query-scheme-1/546b712a-930c-4b5e-9e0d-b10ea8034d98/placeHolder":"","QueryScheme/query-scheme-1/08df3f29-c421-406f-a2b3-122e1b02725f":"主键","QueryScheme/query-scheme-1/08df3f29-c421-406f-a2b3-122e1b02725f/placeHolder":"","QueryScheme/query-scheme-1/8078e759-8443-4b30-a485-d025888b8282":"工厂名称","QueryScheme/query-scheme-1/8078e759-8443-4b30-a485-d025888b8282/placeHolder":"","QueryScheme/query-scheme-1/07798f69-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/07798f69-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/07798f69-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/07798f69-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/07798f69-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/07798f69-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/07798f69-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/07798f69-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/94299687-3b60-4b25-88f8-92fcfde95369":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/94299687-3b60-4b25-88f8-92fcfde95369/placeHolder":"","QueryScheme/query-scheme-1/94299687-3b60-4b25-88f8-92fcfde95369/control/enumValues/true":"true","QueryScheme/query-scheme-1/94299687-3b60-4b25-88f8-92fcfde95369/control/enumValues/false":"false","QueryScheme/query-scheme-1/d4a2ad40-239e-4331-bf0f-a035d1b9285b":"是否工序平衡","QueryScheme/query-scheme-1/d4a2ad40-239e-4331-bf0f-a035d1b9285b/placeHolder":"","QueryScheme/query-scheme-1/d4a2ad40-239e-4331-bf0f-a035d1b9285b/control/enumValues/0":"否","QueryScheme/query-scheme-1/d4a2ad40-239e-4331-bf0f-a035d1b9285b/control/enumValues/1":"是","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工时大工序","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_3135":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","processesName_67897410_67kl":"大工序名称","workshop_Workshop_MomFactoryName_8078e759_9s9n":"工厂名称","momIsProBalance_d4a2ad40_ye8a":"是否工序平衡","GridField/momIsProBalance_d4a2ad40_ye8a/enumData/0":"否","GridField/momIsProBalance_d4a2ad40_ye8a/enumData/1":"是","modalcontainer_3135_yjygsdgxcard_TextBox/workshop_Workshop_MomFactoryName_86ba7621_wew0/placeHolder":"","modalcontainer_3135_yjygsdgxcard_GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/TextBox/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip/placeHolder":"","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_StandardProcess_MomProcessName_8f353871_rd26/editor/TextBox/standardProcess_StandardProcess_MomProcessName_8f353871_3zrv/placeHolder":"","modalcontainer_3135_yjygsdgxcard_standardProcess_StandardProcess_MomProcessName_8f353871_rd26":"标准工序","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_StandardProcess_MomProcessName_8f353871_rd26/editor/standardProcess_StandardProcess_MomProcessName_8f353871_3zrv":"标准工序","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_StandardProcess_MomProcessName_8f353871_rd26/editor/LookupEdit/standardProcess_StandardProcess_MomProcessName_8f353871_3zrv/placeHolder":"","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_StandardProcess_MomProcessName_8f353871_rd26/editor/LookupEdit/standardProcess_StandardProcess_MomProcessName_8f353871_3zrv/dialogTitle":"","modalcontainer_3135_yjygsdgxcard_standardProcess_StandardProcess_MomProcessName_8a4509e4_omgv":"标准工序","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_StandardProcess_MomProcessName_8a4509e4_omgv/editor/standardProcess_StandardProcess_MomProcessName_8a4509e4_24a3":"标准工序","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_StandardProcess_MomProcessName_8a4509e4_omgv/editor/LookupEdit/standardProcess_StandardProcess_MomProcessName_8a4509e4_24a3/placeHolder":"","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_StandardProcess_MomProcessName_8a4509e4_omgv/editor/LookupEdit/standardProcess_StandardProcess_MomProcessName_8a4509e4_24a3/dialogTitle":"","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_8f79b548_79q8/editor/TextBox/standardProcess_8f79b548_xg47/placeHolder":"","modalcontainer_3135_yjygsdgxcard_standardProcess_8f79b548_79q8":"标准工序id","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_8f79b548_79q8/editor/standardProcess_8f79b548_xg47":"标准工序id","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_8f79b548_79q8/editor/LookupEdit/standardProcess_8f79b548_xg47/placeHolder":"","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_8f79b548_79q8/editor/LookupEdit/standardProcess_8f79b548_xg47/dialogTitle":"","modalcontainer_3135_yjygsdgxcard_standardProcess_8f79b548_4pm2":"标准工序id","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_8f79b548_4pm2/editor/standardProcess_8f79b548_bdye":"标准工序id","modalcontainer_3135_yjygsdgxcard_GridField/standardProcess_8f79b548_4pm2/editor/TextBox/standardProcess_8f79b548_bdye/placeHolder":"","modalcontainer_3135_yjygsdgxcard_root-component":"","modalcontainer_3135_yjygsdgxcard_root-layout":"","modalcontainer_3135_yjygsdgxcard_page-header":"","modalcontainer_3135_yjygsdgxcard_header-nav":"","modalcontainer_3135_yjygsdgxcard_header-title-container":"","modalcontainer_3135_yjygsdgxcard_page-header-title":"","modalcontainer_3135_yjygsdgxcard_title":"工时大工序主子表维护","modalcontainer_3135_yjygsdgxcard_page-header-toolbar":"","modalcontainer_3135_yjygsdgxcard_button-add":"新增","modalcontainer_3135_yjygsdgxcard_button-edit":"编辑","modalcontainer_3135_yjygsdgxcard_button-save":"保存","modalcontainer_3135_yjygsdgxcard_button-cancel":"取消","modalcontainer_3135_yjygsdgxcard_main-container":"","modalcontainer_3135_yjygsdgxcard_like-card-container":"","modalcontainer_3135_yjygsdgxcard_basic-form-component-ref":"","modalcontainer_3135_yjygsdgxcard_detail-container":"","modalcontainer_3135_yjygsdgxcard_detail-section":"","modalcontainer_3135_yjygsdgxcard_Section/detail-section/mainTitle":"","modalcontainer_3135_yjygsdgxcard_Section/detail-section/subTitle":"","modalcontainer_3135_yjygsdgxcard_detail-tab":"","modalcontainer_3135_yjygsdgxcard_prosassociationmx-tab-page":"大工序明细工序关联表","modalcontainer_3135_yjygsdgxcard_prosassociationmx-component-ref":"","modalcontainer_3135_yjygsdgxcard_prosassociationmx-tab-toolbar":"","modalcontainer_3135_yjygsdgxcard_prosassociationmxAddButton":"新增","modalcontainer_3135_yjygsdgxcard_prosassociationmxRemoveButton":"删除","modalcontainer_3135_yjygsdgxcard_progrouppermx-tab-page":"大工序班组分配比例表","modalcontainer_3135_yjygsdgxcard_progrouppermx-component-ref":"","modalcontainer_3135_yjygsdgxcard_progrouppermx-tab-toolbar":"","modalcontainer_3135_yjygsdgxcard_progrouppermxAddButton":"新增","modalcontainer_3135_yjygsdgxcard_progrouppermxRemoveButton":"删除","modalcontainer_3135_yjygsdgxcard_basic-form-component":"","modalcontainer_3135_yjygsdgxcard_basic-form-section":"","modalcontainer_3135_yjygsdgxcard_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_3135_yjygsdgxcard_Section/basic-form-section/subTitle":"","modalcontainer_3135_yjygsdgxcard_basic-form-layout":"","modalcontainer_3135_yjygsdgxcard_processesName_2e85594f_kau7":"大工序名称","modalcontainer_3135_yjygsdgxcard_TextBox/processesName_2e85594f_kau7/placeHolder":"","modalcontainer_3135_yjygsdgxcard_workshop_Workshop_MomFactoryName_86ba7621_wew0":"车间","modalcontainer_3135_yjygsdgxcard_LookupEdit/workshop_Workshop_MomFactoryName_86ba7621_wew0/placeHolder":"","modalcontainer_3135_yjygsdgxcard_LookupEdit/workshop_Workshop_MomFactoryName_86ba7621_wew0/dialogTitle":"","modalcontainer_3135_yjygsdgxcard_momIsProBalance_5a81e906_scac":"是否工序平衡","modalcontainer_3135_yjygsdgxcard_EnumField/momIsProBalance_5a81e906_scac/placeHolder":"","modalcontainer_3135_yjygsdgxcard_EnumField/momIsProBalance_5a81e906_scac/enumData/0":"否","modalcontainer_3135_yjygsdgxcard_EnumField/momIsProBalance_5a81e906_scac/enumData/1":"是","modalcontainer_3135_yjygsdgxcard_prosassociationmx-component":"","modalcontainer_3135_yjygsdgxcard_prosassociationmx-component-layout":"","modalcontainer_3135_yjygsdgxcard_dataGrid_prosassociationmx":"","modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_prosassociationmx/lineNumberTitle":"","modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_prosassociationmx/OperateEditButton":"编辑","modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_prosassociationmx/OperateDeleteButton":"删除","modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_prosassociationmx/OperateColumn":"操作","modalcontainer_3135_yjygsdgxcard_standardProcessName_2e18a58c_ffrl":"标准工序名称","modalcontainer_3135_yjygsdgxcard_GridField/standardProcessName_2e18a58c_ffrl/editor/standardProcessName_2e18a58c_1b3j":"标准工序名称","modalcontainer_3135_yjygsdgxcard_GridField/standardProcessName_2e18a58c_ffrl/editor/LookupEdit/standardProcessName_2e18a58c_1b3j/placeHolder":"","modalcontainer_3135_yjygsdgxcard_GridField/standardProcessName_2e18a58c_ffrl/editor/LookupEdit/standardProcessName_2e18a58c_1b3j/dialogTitle":"","modalcontainer_3135_yjygsdgxcard_standardProcessCode_89488133_1x76":"标准工序编码","modalcontainer_3135_yjygsdgxcard_GridField/standardProcessCode_89488133_1x76/editor/standardProcessCode_89488133_wmx4":"标准工序编码","modalcontainer_3135_yjygsdgxcard_GridField/standardProcessCode_89488133_1x76/editor/TextBox/standardProcessCode_89488133_wmx4/placeHolder":"","modalcontainer_3135_yjygsdgxcard_distributionRatio_c539a896_c642":"分配比例","modalcontainer_3135_yjygsdgxcard_GridField/distributionRatio_c539a896_c642/editor/distributionRatio_c539a896_0fmg":"分配比例","modalcontainer_3135_yjygsdgxcard_GridField/distributionRatio_c539a896_c642/editor/NumberSpinner/distributionRatio_c539a896_0fmg/placeHolder":"","modalcontainer_3135_yjygsdgxcard_progrouppermx-component":"","modalcontainer_3135_yjygsdgxcard_progrouppermx-component-layout":"","modalcontainer_3135_yjygsdgxcard_dataGrid_progrouppermx":"","modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_progrouppermx/lineNumberTitle":"","modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_progrouppermx/OperateEditButton":"编辑","modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_progrouppermx/OperateDeleteButton":"删除","modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_progrouppermx/OperateColumn":"操作","modalcontainer_3135_yjygsdgxcard_teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh":"班组名称","modalcontainer_3135_yjygsdgxcard_GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip":"班组名称","modalcontainer_3135_yjygsdgxcard_GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/LookupEdit/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip/placeHolder":"","modalcontainer_3135_yjygsdgxcard_GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/LookupEdit/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip/dialogTitle":"","modalcontainer_3135_yjygsdgxcard_distributionRatio_ce0c1fd1_ulni":"分配比例","modalcontainer_3135_yjygsdgxcard_GridField/distributionRatio_ce0c1fd1_ulni/editor/distributionRatio_ce0c1fd1_irup":"分配比例","modalcontainer_3135_yjygsdgxcard_GridField/distributionRatio_ce0c1fd1_ulni/editor/NumberSpinner/distributionRatio_ce0c1fd1_irup/placeHolder":""}};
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
          const versionKey = "yjygsdgxzb/" + langCode + ".json";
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
