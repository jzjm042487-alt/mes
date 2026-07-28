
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/sketchlibrary/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"QueryScheme/query-scheme-1/aa7c8c7e-7907-4838-a364-ff169de6df4b":"图片","QueryScheme/query-scheme-1/aa7c8c7e-7907-4838-a364-ff169de6df4b/placeHolder":"","diagramFile_Image_aa7c8c7e_6394":"图片","button-view":"查看","toolBarItem-x61a":"上传","toolBarItem-dmms":"预览","diaimg_Image_46210ea7_h7s9":"图片","toolBarItem-avtj":"按钮","QueryScheme/query-scheme-1/7dca8bfc-275d-4cc8-82bf-e236223c90b1":"是否入参","QueryScheme/query-scheme-1/7dca8bfc-275d-4cc8-82bf-e236223c90b1/placeHolder":"","QueryScheme/query-scheme-1/7dca8bfc-275d-4cc8-82bf-e236223c90b1/control/enumValues/0":"true","QueryScheme/query-scheme-1/7dca8bfc-275d-4cc8-82bf-e236223c90b1/control/enumValues/1":"false","isEnteringGinseng_7dca8bfc_amjh":"是否入参","GridField/isEnteringGinseng_7dca8bfc_amjh/enumData/0":"是","GridField/isEnteringGinseng_7dca8bfc_amjh/enumData/1":"否","diagramFileUP_AttachmentId_35f18238_03l0":"附件Id","diagramFileUP_FileName_35f18238_shcg":"附件名称","diagramFileUP_FileSize_35f18238_l3vq":"附件大小","diagramFileUP_FileCreateTime_35f18238_d4mq":"附件上传时间","momISendVal_6e5fd9f1_558o":"是否传值","GridField/momISendVal_6e5fd9f1_558o/formatter/trueText":"是","GridField/momISendVal_6e5fd9f1_558o/formatter/falseText":"否","diagramFileUP_FileCreateTime_35f18238_6ioi":"附件上传时间","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/d194b75e-c5c7-43c0-8dbd-43f498f53ab7":"主键","QueryScheme/query-scheme-1/d194b75e-c5c7-43c0-8dbd-43f498f53ab7/placeHolder":"","QueryScheme/query-scheme-1/76495e42-38d3-4240-b890-7a21588394c5":"版本","QueryScheme/query-scheme-1/76495e42-38d3-4240-b890-7a21588394c5/placeHolder":"","QueryScheme/query-scheme-1/ded3774b-0180-4f21-984e-ed75107c8e5e":"简图名称","QueryScheme/query-scheme-1/ded3774b-0180-4f21-984e-ed75107c8e5e/placeHolder":"","QueryScheme/query-scheme-1/ade9ac47-abd6-4820-8294-8195678ccaa2":"简图编号","QueryScheme/query-scheme-1/ade9ac47-abd6-4820-8294-8195678ccaa2/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"简图图库","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","toolBarItem-f1hh":"查看","button-delete":"删除","page-main":"","modalcontainer_8872":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","diagramName_ded3774b_n7uh":"简图名称","momTemplateValue_ffbabcc0_tyr8":"模板取值","GridField/momTemplateValue_ffbabcc0_tyr8/enumData/1":"是","GridField/momTemplateValue_ffbabcc0_tyr8/enumData/0":"否","diagramCode_ade9ac47_6258":"简图编号","diagramFileimg_a0c966f8_te7m":"简图图片","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFile_Image_dc6f11fa_k7le/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFile_Image_dc6f11fa_k7le":"图片","modalcontainer_8872_sketchlibrarywh_Image/diagramFile_Image_dc6f11fa_k7le/alt":"","modalcontainer_8872_sketchlibrarywh_Image/diagramFileUP_FileName_614d99de_c63v/alt":"","modalcontainer_8872_sketchlibrarywh_diagramFileUP_FileName_614d99de_c63v":"附件名称","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFileUP_FileName_614d99de_c63v/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileName_a2d3bc9a_8j5k":"附件名称","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFiles_FileName_a2d3bc9a_8j5k/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFileUP_FileSize_614d99de_gt9j":"附件大小","modalcontainer_8872_sketchlibrarywh_NumberSpinner/diagramFileUP_FileSize_614d99de_gt9j/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFileUP_FileCreateTime_614d99de_0u02":"附件上传时间","modalcontainer_8872_sketchlibrarywh_DateBox/diagramFileUP_FileCreateTime_614d99de_0u02/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFileUP_AttachmentId_614d99de_5an2":"附件Id","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFileUP_AttachmentId_614d99de_5an2/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_AttachmentId_a2d3bc9a_df0g":"附件Id","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFiles_AttachmentId_a2d3bc9a_df0g/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileName_a2d3bc9a_sk1h":"附件名称","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFiles_FileName_a2d3bc9a_sk1h/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileSize_a2d3bc9a_j1cw":"附件大小","modalcontainer_8872_sketchlibrarywh_NumberSpinner/diagramFiles_FileSize_a2d3bc9a_j1cw/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileCreateTime_a2d3bc9a_hnv8":"附件上传时间","modalcontainer_8872_sketchlibrarywh_DateBox/diagramFiles_FileCreateTime_a2d3bc9a_hnv8/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFileimg_612c70ee_qiuz":"简图图片","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFileimg_612c70ee_qiuz/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_AttachmentId_a2d3bc9a_9lr9":"附件Id","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFiles_AttachmentId_a2d3bc9a_9lr9/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileCreateTime_a2d3bc9a_q6k3":"附件上传时间","modalcontainer_8872_sketchlibrarywh_DateBox/diagramFiles_FileCreateTime_a2d3bc9a_q6k3/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileName_a2d3bc9a_saa4":"附件名称","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFiles_FileName_a2d3bc9a_saa4/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileSize_a2d3bc9a_zf7i":"附件大小","modalcontainer_8872_sketchlibrarywh_NumberSpinner/diagramFiles_FileSize_a2d3bc9a_zf7i/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_AttachmentId_a2d3bc9a_n7gt":"附件Id","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFiles_AttachmentId_a2d3bc9a_n7gt/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileName_a2d3bc9a_pa39":"附件名称","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFiles_FileName_a2d3bc9a_pa39/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileSize_a2d3bc9a_fwfq":"附件大小","modalcontainer_8872_sketchlibrarywh_NumberSpinner/diagramFiles_FileSize_a2d3bc9a_fwfq/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFiles_FileCreateTime_a2d3bc9a_0n5n":"附件上传时间","modalcontainer_8872_sketchlibrarywh_DateBox/diagramFiles_FileCreateTime_a2d3bc9a_0n5n/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFileimg 612c70ee_qftv":"","modalcontainer_8872_sketchlibrarywh_diaimg_Image_62b23b94_00ng":"图片","modalcontainer_8872_sketchlibrarywh_Image/diaimg_Image_62b23b94_00ng/alt":"","modalcontainer_8872_sketchlibrarywh_EnumField/isEnteringGinseng_49511a82_zkr6/placeHolder":"","modalcontainer_8872_sketchlibrarywh_EnumField/isEnteringGinseng_49511a82_zkr6/enumData/0":"true","modalcontainer_8872_sketchlibrarywh_EnumField/isEnteringGinseng_49511a82_zkr6/enumData/1":"false","modalcontainer_8872_sketchlibrarywh_isEnteringGinseng_49511a82_zkr6":"是否入参","modalcontainer_8872_sketchlibrarywh_RadioGroup/isEnteringGinseng_49511a82_zkr6/0":"true","modalcontainer_8872_sketchlibrarywh_RadioGroup/isEnteringGinseng_49511a82_zkr6/1":"false","modalcontainer_8872_sketchlibrarywh_diagramFileimg_612c70ee_qftv":"简图图片","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFileimg_612c70ee_qftv/placeHolder":"","modalcontainer_8872_sketchlibrarywh_isEnteringGinseng_49511a82_qonx":"是否入参","modalcontainer_8872_sketchlibrarywh_RadioGroup/isEnteringGinseng_49511a82_qonx/0":"是","modalcontainer_8872_sketchlibrarywh_RadioGroup/isEnteringGinseng_49511a82_qonx/1":"否","modalcontainer_8872_sketchlibrarywh_momISendVal_458ff765_aa2w":"是否传值","modalcontainer_8872_sketchlibrarywh_root-component":"","modalcontainer_8872_sketchlibrarywh_root-layout":"","modalcontainer_8872_sketchlibrarywh_page-layout":"","modalcontainer_8872_sketchlibrarywh_page-container":"","modalcontainer_8872_sketchlibrarywh_page-header":"","modalcontainer_8872_sketchlibrarywh_header-nav":"","modalcontainer_8872_sketchlibrarywh_header-title-container":"","modalcontainer_8872_sketchlibrarywh_page-header-title":"","modalcontainer_8872_sketchlibrarywh_title":"简图图库维护","modalcontainer_8872_sketchlibrarywh_page-header-toolbar":"","modalcontainer_8872_sketchlibrarywh_button-add":"新增","modalcontainer_8872_sketchlibrarywh_button-edit":"编辑","modalcontainer_8872_sketchlibrarywh_toolBarItem-oyko":"上传","modalcontainer_8872_sketchlibrarywh_basic-form-component-ref":"","modalcontainer_8872_sketchlibrarywh_footer-buttons":"","modalcontainer_8872_sketchlibrarywh_button-save":"保存","modalcontainer_8872_sketchlibrarywh_button-cancel":"取消","modalcontainer_8872_sketchlibrarywh_basic-form-component":"","modalcontainer_8872_sketchlibrarywh_basic-form-section":"","modalcontainer_8872_sketchlibrarywh_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_8872_sketchlibrarywh_Section/basic-form-section/subTitle":"","modalcontainer_8872_sketchlibrarywh_basic-form-layout":"","modalcontainer_8872_sketchlibrarywh_diagramName_98038a1b_iqq8":"简图名称","modalcontainer_8872_sketchlibrarywh_TextBox/diagramName_98038a1b_iqq8/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramCode_4bd9ff31_0y87":"简图编号","modalcontainer_8872_sketchlibrarywh_TextBox/diagramCode_4bd9ff31_0y87/placeHolder":"","modalcontainer_8872_sketchlibrarywh_momTemplateValue_9675dfd8_1t0c":"模板取值","modalcontainer_8872_sketchlibrarywh_RadioGroup/momTemplateValue_9675dfd8_1t0c/1":"是","modalcontainer_8872_sketchlibrarywh_RadioGroup/momTemplateValue_9675dfd8_1t0c/0":"否","modalcontainer_8872_sketchlibrarywh_diagramFileUP_AttachmentId_614d99de_ylwp":"附件Id","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFileUP_AttachmentId_614d99de_ylwp/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFileUP_FileName_614d99de_dq2r":"附件名称","modalcontainer_8872_sketchlibrarywh_TextBox/diagramFileUP_FileName_614d99de_dq2r/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFileUP_FileSize_614d99de_kley":"附件大小","modalcontainer_8872_sketchlibrarywh_NumberSpinner/diagramFileUP_FileSize_614d99de_kley/placeHolder":"","modalcontainer_8872_sketchlibrarywh_diagramFileUP_FileCreateTime_614d99de_aheu":"附件上传时间","modalcontainer_8872_sketchlibrarywh_DateBox/diagramFileUP_FileCreateTime_614d99de_aheu/placeHolder":"","modalcontainer_8872_sketchlibrarywh_header-image":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "sketchlibrary/" + langCode + ".json";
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
