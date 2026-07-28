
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

import { Modalcontainer2807tqckwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKRepository } from '../../models/dgmomglljjckglslcrkrepository';
import { Modalcontainer2807tqckwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer2807tqckwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer2807tqckwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer2807tqckwhmomApplicantLookupPickingHandler } from '../../viewmodels/handlers/momapplicantlookuppickinghandler';
import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'TQCKWH-kxr6-component_tqckwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKRepository },
        Modalcontainer2807tqckwhLangService,
        { provide: NAMESPACE, useValue: 'TQCKWH-kxr6-component_tqckwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2807tqckwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2807tqckwhBasicFormViewmodelUIState },
        TQCKWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer2807tqckwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhmomApplicantLookupPickingHandler, multi: true },
        ]
})
export class Modalcontainer2807tqckwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa')
    momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa: LookupGridComponent;
            
    @ViewChild('momAssignmentGroup_4fd571d3_biuj')
    momAssignmentGroup_4fd571d3_biuj: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer2807tqckwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2807tqckwhLangService,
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
        this.componentManagerService.appendControl('momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa', this.momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa);
        this.componentManagerService.appendControl('momAssignmentGroup_4fd571d3_biuj', this.momAssignmentGroup_4fd571d3_biuj);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_2807_tqckwh_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_2807_tqckwh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWarehouseMomWarehouseMomWarehouseName10075109wdqaDialogTitle = this.langService.transform("modalcontainer_2807_tqckwh_LookupEdit/momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa/dialogTitle", this.lang, "");
    momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa_PlaceHolder = this.langService.transform("modalcontainer_2807_tqckwh_LookupEdit/momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa/placeHolder", this.lang, "");
    momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqaQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomAssignmentGroup4fd571d3biujDialogTitle = this.langService.transform("modalcontainer_2807_tqckwh_LookupEdit/momAssignmentGroup_4fd571d3_biuj/dialogTitle", this.lang, "");
    momAssignmentGroup_4fd571d3_biuj_PlaceHolder = this.langService.transform("modalcontainer_2807_tqckwh_LookupEdit/momAssignmentGroup_4fd571d3_biuj/placeHolder", this.lang, "");
    momAssignmentGroup_4fd571d3_biujQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momDocumentTime_a65bac13_u3je_PlaceHolder = this.langService.transform("modalcontainer_2807_tqckwh_DateBox/momDocumentTime_a65bac13_u3je/placeHolder", this.lang, "");
    momDocumentType_9ef40d24_p014EnumData = [
        {
            "name": this.langService.transform("modalcontainer_2807_tqckwh_EnumField/momDocumentType_9ef40d24_p014/enumData/8", this.lang, "其他出库"),
            "value": "8"
        },
        {
            "name": this.langService.transform("modalcontainer_2807_tqckwh_EnumField/momDocumentType_9ef40d24_p014/enumData/9", this.lang, "其他车间出库"),
            "value": "9"
        }
    ];
    momDocumentType_9ef40d24_p014_PlaceHolder = this.langService.transform("modalcontainer_2807_tqckwh_EnumField/momDocumentType_9ef40d24_p014/placeHolder", this.lang, "");
    momNumber_bf915071_7mth_PlaceHolder = this.langService.transform("modalcontainer_2807_tqckwh_TextBox/momNumber_bf915071_7mth/placeHolder", this.lang, "");
    momApplicant_7166b0e7_2hkv_PlaceHolder = this.langService.transform("modalcontainer_2807_tqckwh_TextBox/momApplicant_7166b0e7_2hkv/placeHolder", this.lang, "");
}