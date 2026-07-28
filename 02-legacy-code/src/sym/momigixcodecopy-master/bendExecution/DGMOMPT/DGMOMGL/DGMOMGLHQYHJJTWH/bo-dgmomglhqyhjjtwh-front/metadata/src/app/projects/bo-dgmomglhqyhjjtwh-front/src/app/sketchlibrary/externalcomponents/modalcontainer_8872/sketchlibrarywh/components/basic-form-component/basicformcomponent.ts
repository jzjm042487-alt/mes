
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer8872sketchlibrarywhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKRepository } from '../../models/dgmomglhqyhjjttkrepository';
import { Modalcontainer8872sketchlibrarywhLangService } from '../../lang/lang-pipe';

import { Modalcontainer8872sketchlibrarywhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer8872sketchlibrarywhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer8872sketchlibrarywhbasicformviewmodeluploadHeadImage1Handler } from '../../viewmodels/handlers/basicformviewmodeluploadheadimage1handler';
import { SketchLibraryWHFrmControllerService as SketchLibraryWHFrmControllerService1 } from '../../services/sketchlibrarywh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'SketchLibraryWH-sst4-component_sketchlibrarywh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKRepository },
        Modalcontainer8872sketchlibrarywhLangService,
        { provide: NAMESPACE, useValue: 'SketchLibraryWH-sst4-component_sketchlibrarywh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer8872sketchlibrarywhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8872sketchlibrarywhBasicFormViewmodelUIState },
        SketchLibraryWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer8872sketchlibrarywhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8872sketchlibrarywhbasicformviewmodeluploadHeadImage1Handler, multi: true },
]
})
export class Modalcontainer8872sketchlibrarywhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer8872sketchlibrarywhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8872sketchlibrarywhLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_8872_sketchlibrarywh_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_8872_sketchlibrarywh_Section/basic-form-section/subTitle", this.lang, "");
    momTemplateValue_9675dfd8_1t0cEnumData = [
        {
            "name": this.langService.transform("modalcontainer_8872_sketchlibrarywh_RadioGroup/momTemplateValue_9675dfd8_1t0c/1", this.lang, "是"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_8872_sketchlibrarywh_RadioGroup/momTemplateValue_9675dfd8_1t0c/0", this.lang, "否"),
            "value": "0"
        }
    ]

    diagramFileUP_FileSize_614d99de_kley_PlaceHolder = this.langService.transform("modalcontainer_8872_sketchlibrarywh_NumericBox/diagramFileUP_FileSize_614d99de_kley/placeHolder", this.lang, "");
    diagramFileUPFileSize614d99deKleyTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 8,
    }
    diagramFileUP_FileCreateTime_614d99de_aheu_PlaceHolder = this.langService.transform("modalcontainer_8872_sketchlibrarywh_DateBox/diagramFileUP_FileCreateTime_614d99de_aheu/placeHolder", this.lang, "");
    diagramName_98038a1b_iqq8_PlaceHolder = this.langService.transform("modalcontainer_8872_sketchlibrarywh_TextBox/diagramName_98038a1b_iqq8/placeHolder", this.lang, "");
    diagramCode_4bd9ff31_0y87_PlaceHolder = this.langService.transform("modalcontainer_8872_sketchlibrarywh_TextBox/diagramCode_4bd9ff31_0y87/placeHolder", this.lang, "");
    diagramFileUP_AttachmentId_614d99de_ylwp_PlaceHolder = this.langService.transform("modalcontainer_8872_sketchlibrarywh_TextBox/diagramFileUP_AttachmentId_614d99de_ylwp/placeHolder", this.lang, "");
    diagramFileUP_FileName_614d99de_dq2r_PlaceHolder = this.langService.transform("modalcontainer_8872_sketchlibrarywh_TextBox/diagramFileUP_FileName_614d99de_dq2r/placeHolder", this.lang, "");
}