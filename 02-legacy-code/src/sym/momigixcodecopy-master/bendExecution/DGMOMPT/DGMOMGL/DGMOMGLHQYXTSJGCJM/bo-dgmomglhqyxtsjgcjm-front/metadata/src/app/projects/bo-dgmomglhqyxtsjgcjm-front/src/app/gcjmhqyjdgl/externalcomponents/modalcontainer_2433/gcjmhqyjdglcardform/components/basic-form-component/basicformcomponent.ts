
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer2433gcjmhqyjdglcardformBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLRepository } from '../../models/gcjmhqyjdglrepository';
import { Modalcontainer2433gcjmhqyjdglcardformLangService } from '../../lang/lang-pipe';

import { Modalcontainer2433gcjmhqyjdglcardformBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer2433gcjmhqyjdglcardformBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'GCJMHQYJDGLCardForm-s30s-component_gcjmhqyjdglcardform_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLRepository },
        Modalcontainer2433gcjmhqyjdglcardformLangService,
        { provide: NAMESPACE, useValue: 'GCJMHQYJDGLCardForm-s30s-component_gcjmhqyjdglcardform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2433gcjmhqyjdglcardformBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2433gcjmhqyjdglcardformBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer2433gcjmhqyjdglcardformBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer2433gcjmhqyjdglcardformBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momBaseLeader_MomBaseLeader_Name_545c1091_r32m')
    momBaseLeader_MomBaseLeader_Name_545c1091_r32m: LookupGridComponent;
            
    @ViewChild('associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s')
    associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer2433gcjmhqyjdglcardformBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2433gcjmhqyjdglcardformLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momBaseLeader_MomBaseLeader_Name_545c1091_r32m', this.momBaseLeader_MomBaseLeader_Name_545c1091_r32m);
        this.componentManagerService.appendControl('associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s', this.associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s);
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomBaseLeaderMomBaseLeaderName545c1091r32mDialogTitle = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseLeader_MomBaseLeader_Name_545c1091_r32m/dialogTitle", this.lang, "");
    momBaseLeader_MomBaseLeader_Name_545c1091_r32m_PlaceHolder = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseLeader_MomBaseLeader_Name_545c1091_r32m/placeHolder", this.lang, "");
    momBaseLeader_MomBaseLeader_Name_545c1091_r32mQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditassociatedComponyAssociatedComponyMomCompanyName45cba777br4sDialogTitle = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s/dialogTitle", this.lang, "");
    associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s_PlaceHolder = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s/placeHolder", this.lang, "");
    associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4sQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momBaseCode_50863fc9_jvoi_PlaceHolder = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momBaseCode_50863fc9_jvoi/placeHolder", this.lang, "");
    momBaseName_292f54d2_pf77_PlaceHolder = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momBaseName_292f54d2_pf77/placeHolder", this.lang, "");
    momBaseAddress_0bcbbc6f_1izs_PlaceHolder = this.langService.transform("modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momBaseAddress_0bcbbc6f_1izs/placeHolder", this.lang, "");
}